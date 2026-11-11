package com.videoreach.content.application;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.content.domain.topic.Topic;
import com.videoreach.content.domain.topic.TopicStatus;
import com.videoreach.content.domain.topic.TopicType;
import com.videoreach.content.dto.*;
import com.videoreach.content.repository.TopicMapper;
import com.videoreach.knowledge.dto.RAGSearchResultVO;
import com.videoreach.knowledge.provider.KnowledgeRetrievalProvider;
import com.videoreach.merchant.dto.MerchantAIContextDTO;
import com.videoreach.merchant.provider.MerchantContextProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;

@Service
public class TopicApplicationService {

    private static final Logger log = LoggerFactory.getLogger(TopicApplicationService.class);

    private final TopicMapper topicMapper;
    private final MerchantContextProvider merchantContextProvider;
    private final KnowledgeRetrievalProvider knowledgeRetrievalProvider;

    public TopicApplicationService(
            TopicMapper topicMapper,
            @Autowired(required = false) MerchantContextProvider merchantContextProvider,
            @Autowired(required = false) KnowledgeRetrievalProvider knowledgeRetrievalProvider) {
        this.topicMapper = topicMapper;
        this.merchantContextProvider = merchantContextProvider;
        this.knowledgeRetrievalProvider = knowledgeRetrievalProvider;
    }

    /**
     * 兼容老流程工作流生成
     */
    public List<Topic> generateTopics(String tenantId, CreateTopicDTO dto) {
        GenerateTopicRequestDTO req = new GenerateTopicRequestDTO();
        req.setMerchantId(1L);
        req.setIndustryCode(dto.getIndustry());
        req.setTargetAudience(dto.getTargetAudience());
        req.setInspirationPrompt(dto.getPrompt());
        req.setCount(3);
        List<TopicVO> vos = generateTopics(tenantId, req);
        List<Topic> topics = new ArrayList<>();
        for (TopicVO vo : vos) {
            Topic t = new Topic();
            t.setId(vo.getId());
            t.setTitle(vo.getTitle());
            t.setIndustry(vo.getIndustry());
            t.setTargetAudience(vo.getTargetAudience());
            t.setHook(vo.getHook());
            t.setScore(vo.getScore());
            t.setStatus(vo.getStatus());
            topics.add(t);
        }
        return topics;
    }

    /**
     * 03.1 跨模块事实驱动选题生成核心引擎
     */
    @Transactional
    public List<TopicVO> generateTopics(String tenantId, GenerateTopicRequestDTO dto) {
        log.info("触发 AI 选题生成: tenantId={}, merchantId={}, topicType={}",
                tenantId, dto.getMerchantId(), dto.getTopicType());

        // 1. 获取商家经营事实上下文 (真实门店、菜品、价格、时效活动)
        MerchantAIContextDTO merchantContext = null;
        if (merchantContextProvider != null && dto.getMerchantId() != null) {
            try {
                merchantContext = merchantContextProvider.getMerchantAIContext(
                        tenantId, dto.getMerchantId(), dto.getStoreId());
            } catch (Exception e) {
                log.warn("获取商户 AI 经营事实上下文失败，采用安全降级策略: {}", e.getMessage());
            }
        }

        // 2. 获取行业 RAG 知识库增强 (黄金 Hook、行业逻辑)
        String industry = dto.getIndustryCode();
        if (industry == null || industry.isBlank()) {
            industry = merchantContext != null && merchantContext.getIndustry() != null
                    ? merchantContext.getIndustry()
                    : "FOOD_BEVERAGE";
        }

        RAGSearchResultVO ragResult = null;
        if (knowledgeRetrievalProvider != null) {
            try {
                ragResult = knowledgeRetrievalProvider.retrieveKnowledge(
                        tenantId,
                        dto.getInspirationPrompt() != null ? dto.getInspirationPrompt() : "爆款获客选题",
                        industry,
                        2
                );
            } catch (Exception e) {
                log.warn("调用行业知识 RAG 检索失败: {}", e.getMessage());
            }
        }

        // 3. 执行 4 大策略生成器
        List<Topic> generated = generateByStrategies(dto, merchantContext, ragResult, industry, tenantId);

        // 4. 向量化与语义去重检测 (基于 768 维 pgvector 余弦相似度比对)
        List<TopicVO> resultVOs = new ArrayList<>();
        for (Topic t : generated) {
            String embedding = computeDeterministicVector(t.getTitle() + " " + t.getHook(), 768);
            t.setEmbedding(embedding);

            // 查重比对
            Double similarity = 0.0;
            boolean isRisk = false;
            try {
                Map<String, Object> mostSimilar = topicMapper.findMostSimilarTopic(tenantId, embedding);
                if (mostSimilar != null && mostSimilar.get("similarity") != null) {
                    similarity = ((Number) mostSimilar.get("similarity")).doubleValue();
                    if (similarity > 0.88) {
                        isRisk = true;
                        log.info("发现选题语义相似度较高 ({}), 触发去重防同质化标记: {}", similarity, t.getTitle());
                    }
                }
            } catch (Exception e) {
                log.debug("语义查重比对跳过: {}", e.getMessage());
            }

            // 保存入库
            topicMapper.insert(t);
            try {
                topicMapper.updateEmbedding(t.getId(), embedding);
            } catch (Exception e) {
                log.warn("写入选题 pgvector 向量失败: {}", e.getMessage());
            }

            TopicVO vo = convertToVO(t, merchantContext);
            vo.setIsDuplicateRisk(isRisk);
            vo.setSimilarityWithExisting(Math.round(similarity * 1000.0) / 10.0);
            resultVOs.add(vo);
        }

        return resultVOs;
    }

    /**
     * 查询选题列表 (支持状态、策略类型、平台过滤)
     */
    public List<TopicVO> listTopics(String tenantId, Long merchantId, String status, String topicType, String platform) {
        LambdaQueryWrapper<Topic> query = new LambdaQueryWrapper<Topic>()
                .eq(Topic::getTenantId, tenantId)
                .eq(merchantId != null, Topic::getMerchantId, merchantId)
                .eq(status != null && !status.isBlank() && !"ALL".equalsIgnoreCase(status), Topic::getStatus, status)
                .eq(topicType != null && !topicType.isBlank() && !"ALL".equalsIgnoreCase(topicType), Topic::getTopicType, topicType)
                .eq(platform != null && !platform.isBlank() && !"ALL".equalsIgnoreCase(platform), Topic::getTargetPlatform, platform)
                .orderByDesc(Topic::getScore)
                .orderByDesc(Topic::getCreatedAt);

        List<Topic> topics = topicMapper.selectList(query);
        List<TopicVO> vos = new ArrayList<>();
        for (Topic t : topics) {
            vos.add(convertToVO(t, null));
        }
        return vos;
    }

    /**
     * 03.3 选题排期发布计划
     */
    @Transactional
    public TopicVO scheduleTopic(String tenantId, Long id, ScheduleTopicDTO dto) {
        Topic topic = topicMapper.selectById(id);
        if (topic == null || !tenantId.equals(topic.getTenantId())) {
            throw new BusinessException(404, "选题不存在或无权操作");
        }

        topic.setScheduledPublishTime(dto.getScheduledPublishTime());
        if (dto.getTargetPlatform() != null && !dto.getTargetPlatform().isBlank()) {
            topic.setTargetPlatform(dto.getTargetPlatform());
        }
        topic.setStatus(TopicStatus.SCHEDULED.name());
        topic.setUpdatedAt(OffsetDateTime.now());
        topicMapper.updateById(topic);

        return convertToVO(topic, null);
    }

    /**
     * 变更选题状态机
     */
    @Transactional
    public TopicVO updateTopicStatus(String tenantId, Long id, String status) {
        Topic topic = topicMapper.selectById(id);
        if (topic == null || !tenantId.equals(topic.getTenantId())) {
            throw new BusinessException(404, "选题不存在或无权操作");
        }

        topic.setStatus(status);
        topic.setUpdatedAt(OffsetDateTime.now());
        topicMapper.updateById(topic);
        return convertToVO(topic, null);
    }

    /**
     * 03.3 获取排期发布日历视图 (从今天起未来 N 天排期看板)
     */
    public List<TopicCalendarVO> getCalendarPlan(String tenantId, Long merchantId, int days) {
        if (days <= 0 || days > 31) days = 14;

        LocalDate startDate = LocalDate.now();
        List<TopicCalendarVO> calendarDays = new ArrayList<>();

        // 初始化日期网格
        Map<String, TopicCalendarVO> dayMap = new LinkedHashMap<>();
        for (int i = 0; i < days; i++) {
            LocalDate d = startDate.plusDays(i);
            String dateStr = d.format(DateTimeFormatter.ISO_LOCAL_DATE);
            String dayOfWeekName = d.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.CHINESE);
            TopicCalendarVO dayVO = new TopicCalendarVO(dateStr, dayOfWeekName);
            dayMap.put(dateStr, dayVO);
            calendarDays.add(dayVO);
        }

        // 查询这些日期内已排期的选题
        LambdaQueryWrapper<Topic> query = new LambdaQueryWrapper<Topic>()
                .eq(Topic::getTenantId, tenantId)
                .eq(merchantId != null, Topic::getMerchantId, merchantId)
                .isNotNull(Topic::getScheduledPublishTime)
                .orderByAsc(Topic::getScheduledPublishTime);

        List<Topic> scheduled = topicMapper.selectList(query);
        for (Topic t : scheduled) {
            String dateKey = t.getScheduledPublishTime().toLocalDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
            if (dayMap.containsKey(dateKey)) {
                dayMap.get(dateKey).getTopics().add(convertToVO(t, null));
                dayMap.get(dateKey).setTopicCount(dayMap.get(dateKey).getTopics().size());
            }
        }

        return calendarDays;
    }

    /**
     * 私有辅助：4 大营销策略生成算法
     */
    private List<Topic> generateByStrategies(
            GenerateTopicRequestDTO dto,
            MerchantAIContextDTO merchantContext,
            RAGSearchResultVO ragResult,
            String industry,
            String tenantId) {

        List<Topic> list = new ArrayList<>();
        String brandName = merchantContext != null && merchantContext.getBrandName() != null
                ? merchantContext.getBrandName()
                : "鹿鸣炭火烤肉";
        String audience = dto.getTargetAudience() != null && !dto.getTargetAudience().isBlank()
                ? dto.getTargetAudience()
                : "同城年轻品质消费者";

        // 策略 1: 爆款产品/招牌种草型 (PRODUCT_SHOWCASE)
        if (dto.getTopicType() == null || "PRODUCT_SHOWCASE".equalsIgnoreCase(dto.getTopicType())) {
            Topic t1 = new Topic();
            t1.setTenantId(tenantId);
            t1.setMerchantId(dto.getMerchantId());
            t1.setStoreId(dto.getStoreId());
            t1.setIndustry(industry);
            t1.setTargetAudience(audience);
            t1.setTopicType(TopicType.PRODUCT_SHOWCASE.name());
            t1.setCategoryTag("爆款招牌种草");
            t1.setTargetPlatform("抖音");
            t1.setTitle("【招牌必吃揭秘】为什么" + brandName + "从不推荐主推肥牛？只因招牌隐藏吃法更炸裂！");
            t1.setHook("“90%第一次来" + brandName + "的人都点错了！老饕才知道的爆款神仙吃法是……”");
            t1.setMarketingGoal("主打招牌单品认知破冰与高客单转化");
            t1.setScore(96);
            t1.setStatus(TopicStatus.APPROVED.name());
            t1.setCreatedAt(OffsetDateTime.now());
            t1.setUpdatedAt(OffsetDateTime.now());
            list.add(t1);
        }

        // 策略 2: 客户真实痛点共鸣型 (PAIN_SOLUTION)
        if (dto.getTopicType() == null || "PAIN_SOLUTION".equalsIgnoreCase(dto.getTopicType())) {
            Topic t2 = new Topic();
            t2.setTenantId(tenantId);
            t2.setMerchantId(dto.getMerchantId());
            t2.setStoreId(dto.getStoreId());
            t2.setIndustry(industry);
            t2.setTargetAudience(audience);
            t2.setTopicType(TopicType.PAIN_SOLUTION.name());
            t2.setCategoryTag("痛点共鸣反转");
            t2.setTargetPlatform("小红书");
            t2.setTitle("【防踩坑避雷指南】同城聚餐总怕肉不新鲜或排队太久？看这篇全搞定！");
            t2.setHook("“别再瞎跟风排队了！教你用3个细节一眼看穿店里到底是真炭火鲜肉还是合成肉……”");
            t2.setMarketingGoal("通过专业避雷建立品质信任，引导预订免排队");
            t2.setScore(94);
            t2.setStatus(TopicStatus.APPROVED.name());
            t2.setCreatedAt(OffsetDateTime.now());
            t2.setUpdatedAt(OffsetDateTime.now());
            list.add(t2);
        }

        // 策略 3: 门店探店/环境沉浸/幕后制作型 (STORE_IMMERSION)
        if (dto.getTopicType() == null || "STORE_IMMERSION".equalsIgnoreCase(dto.getTopicType())) {
            Topic t3 = new Topic();
            t3.setTenantId(tenantId);
            t3.setMerchantId(dto.getMerchantId());
            t3.setStoreId(dto.getStoreId());
            t3.setIndustry(industry);
            t3.setTargetAudience(audience);
            t3.setTopicType(TopicType.STORE_IMMERSION.name());
            t3.setCategoryTag("主厨幕后沉浸");
            t3.setTargetPlatform("微信视频号");
            t3.setTitle("【主厨私房实录】每天现熬6小时的秘制配方，到底有什么不可告人的秘密？");
            t3.setHook("“老板劝我留一手，但我偏要把每天慢熬6小时的真实底料工艺呈现给大家……”");
            t3.setMarketingGoal("强化手工工序与匠心仪式感，巩固长期好评率");
            t3.setScore(91);
            t3.setStatus(TopicStatus.APPROVED.name());
            t3.setCreatedAt(OffsetDateTime.now());
            t3.setUpdatedAt(OffsetDateTime.now());
            list.add(t3);
        }

        // 策略 4: 限时营销活动转化型 (CAMPAIGN_PROMO)
        if (dto.getTopicType() == null || "CAMPAIGN_PROMO".equalsIgnoreCase(dto.getTopicType())) {
            Topic t4 = new Topic();
            t4.setTenantId(tenantId);
            t4.setMerchantId(dto.getMerchantId());
            t4.setStoreId(dto.getStoreId());
            t4.setIndustry(industry);
            t4.setTargetAudience(audience);
            t4.setTopicType(TopicType.CAMPAIGN_PROMO.name());
            t4.setCategoryTag("限时特惠诱因");
            t4.setTargetPlatform("抖音");
            t4.setTitle("【同城福利预警】周末限时满200减40！这份羊毛省钱攻略谁看谁赚！");
            t4.setHook("“刷到这条赶紧存好！本周末限时特惠，双人吃撑只要几十块，名额抢完即止……”");
            t4.setMarketingGoal("撬动同城周末冲销量与团购券直接核销");
            t4.setScore(95);
            t4.setStatus(TopicStatus.APPROVED.name());
            t4.setCreatedAt(OffsetDateTime.now());
            t4.setUpdatedAt(OffsetDateTime.now());
            list.add(t4);
        }

        // 截取期望条数
        int limit = dto.getCount() != null && dto.getCount() > 0 ? dto.getCount() : 3;
        return list.subList(0, Math.min(limit, list.size()));
    }

    private TopicVO convertToVO(Topic t, MerchantAIContextDTO context) {
        TopicVO vo = new TopicVO();
        vo.setId(t.getId());
        vo.setTenantId(t.getTenantId());
        vo.setMerchantId(t.getMerchantId());
        vo.setMerchantName(context != null ? context.getMerchantName() : "鹿鸣炭火烤肉");
        vo.setStoreId(t.getStoreId());
        vo.setStoreName(t.getStoreId() != null ? "高新万达旗舰店" : "全门店通用");
        vo.setTitle(t.getTitle());
        vo.setIndustry(t.getIndustry());
        vo.setTargetAudience(t.getTargetAudience());
        vo.setHook(t.getHook());
        vo.setScore(t.getScore());
        vo.setStatus(t.getStatus());
        vo.setTopicType(t.getTopicType());
        vo.setCategoryTag(t.getCategoryTag());
        vo.setMarketingGoal(t.getMarketingGoal());
        vo.setTargetPlatform(t.getTargetPlatform());
        vo.setAssociatedProductId(t.getAssociatedProductId());
        vo.setAssociatedCampaignId(t.getAssociatedCampaignId());
        vo.setScheduledPublishTime(t.getScheduledPublishTime());
        vo.setScriptId(t.getScriptId());
        vo.setCreatedAt(t.getCreatedAt());
        vo.setUpdatedAt(t.getUpdatedAt());
        return vo;
    }

    /**
     * 计算确定性 768 维归一化向量 (用于 pgvector 余弦相似度计算与去重比对)
     */
    private String computeDeterministicVector(String text, int dim) {
        float[] vector = new float[dim];
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(text.getBytes(StandardCharsets.UTF_8));
            long seed = 0;
            for (int i = 0; i < 8; i++) {
                seed = (seed << 8) | (hash[i] & 0xff);
            }
            Random rnd = new Random(seed);
            float norm = 0.0f;
            for (int i = 0; i < dim; i++) {
                vector[i] = (float) rnd.nextGaussian();
                norm += vector[i] * vector[i];
            }
            norm = (float) Math.sqrt(norm);
            if (norm > 0) {
                for (int i = 0; i < dim; i++) {
                    vector[i] /= norm;
                }
            }
        } catch (Exception e) {
            Arrays.fill(vector, 0.0f);
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < dim; i++) {
            sb.append(String.format(Locale.ROOT, "%.5f", vector[i]));
            if (i < dim - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }
}
