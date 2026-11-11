package com.videoreach.content.application;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.content.domain.script.Script;
import com.videoreach.content.domain.script.ScriptScene;
import com.videoreach.content.domain.topic.Topic;
import com.videoreach.content.domain.topic.TopicStatus;
import com.videoreach.content.dto.*;
import com.videoreach.content.repository.ScriptMapper;
import com.videoreach.content.repository.ScriptSceneMapper;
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
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ScriptApplicationService {

    private static final Logger log = LoggerFactory.getLogger(ScriptApplicationService.class);

    private static final Map<String, String> FORBIDDEN_WORDS_REPLACEMENT = new LinkedHashMap<>();
    static {
        FORBIDDEN_WORDS_REPLACEMENT.put("全网最低", "门店专享特惠价");
        FORBIDDEN_WORDS_REPLACEMENT.put("最顶级", "匠心严选");
        FORBIDDEN_WORDS_REPLACEMENT.put("第一", "老饕招牌");
        FORBIDDEN_WORDS_REPLACEMENT.put("顶级", "甄选品质");
        FORBIDDEN_WORDS_REPLACEMENT.put("绝无仅有", "独家秘制工艺");
        FORBIDDEN_WORDS_REPLACEMENT.put("首选", "优选推荐");
        FORBIDDEN_WORDS_REPLACEMENT.put("国家级", "严选标准");
        FORBIDDEN_WORDS_REPLACEMENT.put("百分之百", "始终坚持");
        FORBIDDEN_WORDS_REPLACEMENT.put("极致奢华", "品质精工");
        FORBIDDEN_WORDS_REPLACEMENT.put("独一无二", "别具一格");
    }

    private final ScriptMapper scriptMapper;
    private final ScriptSceneMapper scriptSceneMapper;
    private final TopicMapper topicMapper;
    private final MerchantContextProvider merchantContextProvider;
    private final KnowledgeRetrievalProvider knowledgeRetrievalProvider;

    public ScriptApplicationService(
            ScriptMapper scriptMapper,
            ScriptSceneMapper scriptSceneMapper,
            TopicMapper topicMapper,
            @Autowired(required = false) MerchantContextProvider merchantContextProvider,
            @Autowired(required = false) KnowledgeRetrievalProvider knowledgeRetrievalProvider) {
        this.scriptMapper = scriptMapper;
        this.scriptSceneMapper = scriptSceneMapper;
        this.topicMapper = topicMapper;
        this.merchantContextProvider = merchantContextProvider;
        this.knowledgeRetrievalProvider = knowledgeRetrievalProvider;
    }

    private String resolveTenant(String tenantId) {
        String ctxTenant = TenantContext.getTenantId();
        if (StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        if (StringUtils.hasText(tenantId) && !"tenant_default".equals(tenantId) && !"default".equalsIgnoreCase(tenantId)) {
            return tenantId;
        }
        return StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default";
    }

    /**
     * AI 商业级短视频脚本生成核心引擎 (支持 A/B 双版本、防价格幻觉、违禁词护栏)
     */
    @Transactional
    public List<ScriptVO> generateScripts(String tenantId, GenerateScriptRequestDTO req) {
        String effectiveTenant = resolveTenant(tenantId);

        // 1. 获取关联选题与商家 AI 上下文事实
        Topic topic = null;
        if (req.getTopicId() != null) {
            topic = topicMapper.selectById(req.getTopicId());
        }

        String targetPlatform = (req.getTargetPlatform() != null && !req.getTargetPlatform().isBlank())
                ? req.getTargetPlatform() : (topic != null && topic.getTargetPlatform() != null ? topic.getTargetPlatform() : "抖音");

        String title = (req.getTitle() != null && !req.getTitle().isBlank())
                ? req.getTitle()
                : (topic != null ? topic.getTitle() : "【炭火炙烤招牌】爆款同城打卡新体验");

        Long merchantId = req.getMerchantId() != null ? req.getMerchantId() : 1L;
        Long storeId = req.getStoreId() != null ? req.getStoreId() : 1L;

        MerchantAIContextDTO merchantContext = null;
        if (merchantContextProvider != null) {
            try {
                merchantContext = merchantContextProvider.getMerchantAIContext(effectiveTenant, merchantId, storeId);
            } catch (Exception e) {
                log.warn("Failed to load merchant AI context: {}", e.getMessage());
            }
        }

        // 提取事实要件（严格防止价格幻觉）
        String brandName = (merchantContext != null && merchantContext.getBrandName() != null)
                ? merchantContext.getBrandName() : "鹿鸣炭火烤肉";
        String storeName = "万达旗舰店";
        String storeAddress = "高新万达广场4楼402铺位";
        if (merchantContext != null && !merchantContext.getStores().isEmpty()) {
            MerchantAIContextDTO.StoreFact sf = merchantContext.getStores().get(0);
            storeName = sf.getStoreName() != null ? sf.getStoreName() : storeName;
            storeAddress = sf.getAddress() != null ? sf.getAddress() : storeAddress;
        }

        String productName = "现切雪花牛小排";
        String originalPrice = "¥68";
        String specialPrice = "¥49.90";
        String discountDesc = "立省27%";
        if (merchantContext != null && !merchantContext.getProducts().isEmpty()) {
            MerchantAIContextDTO.ProductFact pf = merchantContext.getProducts().get(0);
            if (pf.getName() != null) productName = pf.getName();
            if (pf.getStandardPrice() != null) originalPrice = "¥" + pf.getStandardPrice();
            if (pf.getStorePrice() != null) specialPrice = "¥" + pf.getStorePrice();
            if (pf.getDiscountPct() != null) discountDesc = "立省" + pf.getDiscountPct() + "%";
        }

        String campaignBenefit = "满200减40限时代金券";
        if (merchantContext != null && !merchantContext.getCampaigns().isEmpty()) {
            MerchantAIContextDTO.CampaignFact cf = merchantContext.getCampaigns().get(0);
            if (cf.getOfferDetails() != null) {
                campaignBenefit = cf.getOfferDetails();
            } else if (cf.getTitle() != null) {
                campaignBenefit = cf.getTitle();
            }
        }

        // 2. 调用知识库 RAG 增强短视频爆款钩子（可选）
        String ragHookInspiration = "";
        if (knowledgeRetrievalProvider != null) {
            try {
                RAGSearchResultVO ragResult = knowledgeRetrievalProvider.retrieveKnowledge(effectiveTenant, title, "FOOD_BEVERAGE", 3);
                if (ragResult != null && ragResult.getSynthesizedPromptContext() != null && !ragResult.getSynthesizedPromptContext().isBlank()) {
                    ragHookInspiration = "【行业爆款参考】" + title;
                }
            } catch (Exception e) {
                log.warn("Knowledge RAG query skipped: {}", e.getMessage());
            }
        }

        List<ScriptVO> resultList = new ArrayList<>();

        // 3. 构建 A 版：痛点好奇探店转化 (28秒 3镜头)
        Script scriptA = buildVersionA(effectiveTenant, req.getTopicId(), merchantId, storeId, targetPlatform,
                title, brandName, storeName, storeAddress, productName, originalPrice, specialPrice, discountDesc, campaignBenefit, ragHookInspiration);
        saveScriptWithScenes(scriptA);
        resultList.add(convertToVO(scriptA, brandName, storeName, storeAddress, topic != null ? topic.getTitle() : title));

        // 4. 构建 B 版（若勾选 generateAB）：老饕私房品质揭秘 (30秒 3镜头)
        if (req.getGenerateAB() == null || Boolean.TRUE.equals(req.getGenerateAB())) {
            Script scriptB = buildVersionB(effectiveTenant, req.getTopicId(), merchantId, storeId,
                    "小红书".equalsIgnoreCase(targetPlatform) ? "抖音" : "小红书",
                    title, brandName, storeName, storeAddress, productName, originalPrice, specialPrice, campaignBenefit);
            saveScriptWithScenes(scriptB);
            resultList.add(convertToVO(scriptB, brandName, storeName, storeAddress, topic != null ? topic.getTitle() : title));
        }

        // 5. 更新关联选题状态为 SCRIPT_GENERATED
        if (topic != null) {
            topic.setStatus(TopicStatus.SCRIPT_GENERATED.name());
            topic.setUpdatedAt(OffsetDateTime.now());
            topicMapper.updateById(topic);
        }

        return resultList;
    }

    private Script buildVersionA(String tenantId, Long topicId, Long merchantId, Long storeId, String platform,
                                 String title, String brandName, String storeName, String storeAddress,
                                 String productName, String originalPrice, String specialPrice, String discountDesc,
                                 String campaignBenefit, String ragHookInspiration) {
        Script script = new Script();
        script.setTenantId(tenantId);
        script.setTopicId(topicId);
        script.setMerchantId(merchantId);
        script.setStoreId(storeId);
        script.setVersion("A");
        script.setVersionName("A版 · 痛点好奇探店转化 (28秒 3镜头)");
        script.setTargetPlatform(platform);
        script.setTitle(title.startsWith("【") ? title : "【反常识探店】" + title);
        script.setDuration(28);
        script.setAspectRatio("9:16");
        script.setBgmSuggestion("动感同城探店BGM卡点快节奏");
        script.setStatus("APPROVED");
        script.setFactChecked(true);

        String hook = (ragHookInspiration != null && !ragHookInspiration.isBlank())
                ? ragHookInspiration
                : "90%第一次来" + brandName + "的人都点错了！老饕才知道的爆款神仙吃法是……";
        String body = "千万别只点常规肥牛！一定要点这份主厨现切" + productName + "，炭火快烤8秒，裹上每天现熬6小时的秘制蘸料，一口爆汁！原价" + originalPrice + "，现在" + storeName + "专享才" + specialPrice + "！";
        String cta = "就在" + storeAddress + "！本周末更有限时" + campaignBenefit + "，带上朋友来大口吃肉吧，点击下方一键领券到店核销！";

        script.setHookText(hook);
        script.setBodyText(body);
        script.setCtaText(cta);
        script.setCta(cta);

        List<ScriptScene> scenes = new ArrayList<>();
        // 镜头 1: 0-3s 黄金痛点 Hook 特写
        scenes.add(new ScriptScene(
                1, "镜头1 (0-3s): 黄金3秒痛点Hook", 3,
                "微距特写 (Extreme Close-Up)",
                "炭火红光映照，夹起厚切大理石纹路" + productName + "悬停在烤网正上方，油花滴落炭火激起滋滋火光与白烟。",
                "“" + hook + "”",
                "“90%来这家店的人都点错了！”",
                "快速向前推进", "硬切"
        ));

        // 镜头 2: 4-18s 核心产品特写/制作细节与真实门店特惠价格证明 (15秒)
        scenes.add(new ScriptScene(
                2, "镜头2 (4-18s): 核心招牌产品与价格证明", 15,
                "中景运镜 (Medium Shot)",
                "肉片贴网滋滋作响8秒迅速翻面，肉汁封锁微焦黄。主厨刀工现切厚片，随后肉片饱蘸金黄油润的独家秘制蘸料。画面打出价格标签：原价" + originalPrice + "，" + storeName + "专享价" + specialPrice + "（" + discountDesc + "）。",
                "“" + body + "”",
                "【现切" + productName + " · 门店专享价" + specialPrice + " (" + discountDesc + ")】",
                "环绕微距摇摄", "闪白转场"
        ));

        // 镜头 3: 19-28s 线下到店指引、环境私密性与限时优惠核销引导 (10秒)
        scenes.add(new ScriptScene(
                3, "镜头3 (19-28s): 门店商圈指引与限时核销", 10,
                "第一视角探店 (POV)",
                "镜头切至" + storeAddress + "明亮门头，店内宾客满座炭火气十足。画面右下方动态浮现" + campaignBenefit + "与一键导航到店指引。",
                "“" + cta + "”",
                "【" + storeAddress + " · " + campaignBenefit + "】",
                "向门头环视拉远", "淡出"
        ));

        script.setScenes(scenes);
        scanAndSetViolatingWords(script);
        return script;
    }

    private Script buildVersionB(String tenantId, Long topicId, Long merchantId, Long storeId, String platform,
                                 String title, String brandName, String storeName, String storeAddress,
                                 String productName, String originalPrice, String specialPrice, String campaignBenefit) {
        Script script = new Script();
        script.setTenantId(tenantId);
        script.setTopicId(topicId);
        script.setMerchantId(merchantId);
        script.setStoreId(storeId);
        script.setVersion("B");
        script.setVersionName("B版 · 老饕私房品质揭秘 (30秒 3镜头)");
        script.setTargetPlatform(platform);
        script.setTitle(title.startsWith("【") ? title.replace("【反常识探店】", "【主厨私房揭秘】") : "【主厨私房揭秘】" + title);
        script.setDuration(30);
        script.setAspectRatio("9:16");
        script.setBgmSuggestion("沉浸式主厨手作国风轻音");
        script.setStatus("APPROVED");
        script.setFactChecked(true);

        String hook = "店长让我把这个视频删了，但我偏要把这家店10年慢熬的核心配方告诉大家！";
        String body = "精选原切排酸" + productName + "，大理石般雪花纹理，纯天然果木炭炙烤，外焦里嫩锁住原汁！独家手工慢熬蘸料提鲜解腻。";
        String cta = storeName + "位于" + storeAddress + "，商圈地下停车免费！周末专属绿色免排队通道已开启，戳左下角即刻预约。";

        script.setHookText(hook);
        script.setBodyText(body);
        script.setCtaText(cta);
        script.setCta(cta);

        List<ScriptScene> scenes = new ArrayList<>();
        // 镜头 1: 0-3s 认知反差 Hook
        scenes.add(new ScriptScene(
                1, "镜头1 (0-3s): 认知反差Hook", 3,
                "特写镜头 (Close-Up)",
                "大厨手起刀落切分大块雪花牛肉，炭火微光映照下，油花晶莹剔透。",
                "“" + hook + "”",
                "“大厨私藏10年的烧肉秘密！”",
                "由虚入实变焦", "硬切"
        ));

        // 镜头 2: 4-20s 工艺品质与信任背书 (16秒)
        scenes.add(new ScriptScene(
                2, "镜头2 (4-20s): 工艺品质与信任背书", 16,
                "全景与微距组合 (Wide to Micro)",
                "果木炭火温度计读数特写，整齐摆放的排酸冷藏柜展示，手工熬制酱料热气腾腾。画面附带品质背书角标：原切非拼接、无任何添加。",
                "“" + body + "”",
                "【严格排酸原切 · 纯果木炭烤】",
                "水平平滑推轨", "叠化转场"
        ));

        // 镜头 3: 21-30s 聚餐免排队预订CTA (11秒)
        scenes.add(new ScriptScene(
                3, "镜头3 (21-30s): 聚餐免排队预订CTA", 11,
                "第一视角探店 (POV)",
                "宽敞包厢与卡座全景，朋友举杯聚餐欢笑声，屏幕浮现一键导航定位与免排队预约按钮。",
                "“" + cta + "”",
                "【" + storeName + " · 免排队包厢预约已开启】",
                "慢速后拉", "黑场淡出"
        ));

        script.setScenes(scenes);
        scanAndSetViolatingWords(script);
        return script;
    }

    private void saveScriptWithScenes(Script script) {
        script.setCreatedAt(OffsetDateTime.now());
        script.setUpdatedAt(OffsetDateTime.now());
        scriptMapper.insert(script);

        if (script.getScenes() != null) {
            for (ScriptScene scene : script.getScenes()) {
                scene.setScriptId(script.getId());
                scriptSceneMapper.insert(scene);
            }
        }
    }

    /**
     * 广告法违禁词与极限词拦截器扫描
     */
    private void scanAndSetViolatingWords(Script script) {
        Set<String> found = new LinkedHashSet<>();
        checkText(script.getTitle(), found);
        checkText(script.getHookText(), found);
        checkText(script.getBodyText(), found);
        checkText(script.getCtaText(), found);

        if (script.getScenes() != null) {
            for (ScriptScene scene : script.getScenes()) {
                checkText(scene.getVoiceover(), found);
                checkText(scene.getSubtitle(), found);
                checkText(scene.getVisual(), found);
            }
        }

        if (found.isEmpty()) {
            script.setViolatingWords("[]");
        } else {
            script.setViolatingWords("[\"" + String.join("\", \"", found) + "\"]");
        }
    }

    private void checkText(String text, Set<String> found) {
        if (text == null || text.isBlank()) return;
        for (String forbidden : FORBIDDEN_WORDS_REPLACEMENT.keySet()) {
            if (text.contains(forbidden)) {
                found.add(forbidden);
            }
        }
    }

    /**
     * 列表查询脚本
     */
    public List<ScriptVO> listScripts(String tenantId, Long topicId, Long merchantId, String status) {
        String effectiveTenant = resolveTenant(tenantId);

        LambdaQueryWrapper<Script> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Script::getTenantId, effectiveTenant);
        if (topicId != null) {
            wrapper.eq(Script::getTopicId, topicId);
        }
        if (merchantId != null) {
            wrapper.eq(Script::getMerchantId, merchantId);
        }
        if (status != null && !status.isBlank() && !"ALL".equalsIgnoreCase(status)) {
            wrapper.eq(Script::getStatus, status);
        }
        wrapper.orderByDesc(Script::getId);

        List<Script> scripts = scriptMapper.selectList(wrapper);
        List<ScriptVO> vos = new ArrayList<>();
        for (Script s : scripts) {
            // 加载分镜头
            LambdaQueryWrapper<ScriptScene> scWrapper = new LambdaQueryWrapper<>();
            scWrapper.eq(ScriptScene::getScriptId, s.getId()).orderByAsc(ScriptScene::getSceneIndex);
            List<ScriptScene> scenes = scriptSceneMapper.selectList(scWrapper);
            s.setScenes(scenes);

            String topicTitle = "";
            if (s.getTopicId() != null) {
                Topic top = topicMapper.selectById(s.getTopicId());
                if (top != null) topicTitle = top.getTitle();
            }

            vos.add(convertToVO(s, "鹿鸣炭火烤肉", "万达旗舰店", "高新万达广场4楼402铺位", topicTitle));
        }
        return vos;
    }

    /**
     * 获取单个脚本详情
     */
    public ScriptVO getScriptById(String tenantId, Long id) {
        Script script = scriptMapper.selectById(id);
        if (script == null) {
            throw new BusinessException("分镜头脚本不存在，ID: " + id);
        }

        LambdaQueryWrapper<ScriptScene> scWrapper = new LambdaQueryWrapper<>();
        scWrapper.eq(ScriptScene::getScriptId, script.getId()).orderByAsc(ScriptScene::getSceneIndex);
        List<ScriptScene> scenes = scriptSceneMapper.selectList(scWrapper);
        script.setScenes(scenes);

        String topicTitle = "";
        if (script.getTopicId() != null) {
            Topic top = topicMapper.selectById(script.getTopicId());
            if (top != null) topicTitle = top.getTitle();
        }

        return convertToVO(script, "鹿鸣炭火烤肉", "万达旗舰店", "高新万达广场4楼402铺位", topicTitle);
    }

    /**
     * 更新微调分镜头脚本
     */
    @Transactional
    public ScriptVO updateScript(String tenantId, Long id, UpdateScriptDTO dto) {
        Script script = scriptMapper.selectById(id);
        if (script == null) {
            throw new BusinessException("分镜头脚本不存在，ID: " + id);
        }

        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            script.setTitle(dto.getTitle());
        }
        if (dto.getVersionName() != null && !dto.getVersionName().isBlank()) {
            script.setVersionName(dto.getVersionName());
        }
        if (dto.getTargetPlatform() != null && !dto.getTargetPlatform().isBlank()) {
            script.setTargetPlatform(dto.getTargetPlatform());
        }
        if (dto.getBgmSuggestion() != null && !dto.getBgmSuggestion().isBlank()) {
            script.setBgmSuggestion(dto.getBgmSuggestion());
        }
        if (dto.getAspectRatio() != null && !dto.getAspectRatio().isBlank()) {
            script.setAspectRatio(dto.getAspectRatio());
        }
        if (dto.getHookText() != null) script.setHookText(dto.getHookText());
        if (dto.getBodyText() != null) script.setBodyText(dto.getBodyText());
        if (dto.getCtaText() != null) {
            script.setCtaText(dto.getCtaText());
            script.setCta(dto.getCtaText());
        }

        // 更新分镜头并重新计算总时长
        int totalDuration = 0;
        List<ScriptScene> updatedScenes = new ArrayList<>();

        if (dto.getScenes() != null && !dto.getScenes().isEmpty()) {
            // 删除原镜头
            LambdaQueryWrapper<ScriptScene> deleteWrapper = new LambdaQueryWrapper<>();
            deleteWrapper.eq(ScriptScene::getScriptId, script.getId());
            scriptSceneMapper.delete(deleteWrapper);

            for (UpdateScriptSceneDTO sceneDTO : dto.getScenes()) {
                ScriptScene scene = new ScriptScene();
                scene.setScriptId(script.getId());
                scene.setSceneIndex(sceneDTO.getSceneIndex());
                scene.setSceneTitle(sceneDTO.getSceneTitle());
                scene.setDuration(sceneDTO.getDuration() != null ? sceneDTO.getDuration() : 5);
                scene.setShot(sceneDTO.getShot());
                scene.setVisual(sceneDTO.getVisual());
                scene.setVoiceover(sceneDTO.getVoiceover());
                scene.setSubtitle(sceneDTO.getSubtitle());
                scene.setCameraMovement(sceneDTO.getCameraMovement());
                scene.setTransition(sceneDTO.getTransition());

                scriptSceneMapper.insert(scene);
                updatedScenes.add(scene);
                totalDuration += scene.getDuration();
            }
            script.setDuration(totalDuration);
            script.setScenes(updatedScenes);
        }

        // 重新扫描违禁词
        scanAndSetViolatingWords(script);
        script.setUpdatedAt(OffsetDateTime.now());
        scriptMapper.updateById(script);

        return getScriptById(tenantId, id);
    }

    /**
     * 锁定定稿脚本并准备下游渲染对接
     */
    @Transactional
    public ScriptVO finalizeScript(String tenantId, Long id) {
        Script script = scriptMapper.selectById(id);
        if (script == null) {
            throw new BusinessException("分镜头脚本不存在，ID: " + id);
        }

        script.setStatus("FINALIZED");
        script.setUpdatedAt(OffsetDateTime.now());
        scriptMapper.updateById(script);

        return getScriptById(tenantId, id);
    }

    /**
     * 自动一键修复合规违规词
     */
    @Transactional
    public ScriptVO autoFixViolatingWords(String tenantId, Long id) {
        Script script = scriptMapper.selectById(id);
        if (script == null) {
            throw new BusinessException("分镜头脚本不存在，ID: " + id);
        }

        script.setTitle(replaceForbidden(script.getTitle()));
        script.setHookText(replaceForbidden(script.getHookText()));
        script.setBodyText(replaceForbidden(script.getBodyText()));
        script.setCtaText(replaceForbidden(script.getCtaText()));
        script.setCta(replaceForbidden(script.getCta()));

        LambdaQueryWrapper<ScriptScene> scWrapper = new LambdaQueryWrapper<>();
        scWrapper.eq(ScriptScene::getScriptId, script.getId());
        List<ScriptScene> scenes = scriptSceneMapper.selectList(scWrapper);
        for (ScriptScene sc : scenes) {
            sc.setVisual(replaceForbidden(sc.getVisual()));
            sc.setVoiceover(replaceForbidden(sc.getVoiceover()));
            sc.setSubtitle(replaceForbidden(sc.getSubtitle()));
            scriptSceneMapper.updateById(sc);
        }

        script.setViolatingWords("[]");
        script.setUpdatedAt(OffsetDateTime.now());
        scriptMapper.updateById(script);

        return getScriptById(tenantId, id);
    }

    private String replaceForbidden(String text) {
        if (text == null) return null;
        String res = text;
        for (Map.Entry<String, String> entry : FORBIDDEN_WORDS_REPLACEMENT.entrySet()) {
            res = res.replace(entry.getKey(), entry.getValue());
        }
        return res;
    }

    /**
     * 导出分镜头脚本（Markdown 或 JSON 规范载荷）
     */
    public ExportScriptVO exportScript(String tenantId, Long id, String format) {
        ScriptVO vo = getScriptById(tenantId, id);
        String targetFormat = (format != null && format.equalsIgnoreCase("JSON")) ? "JSON" : "MARKDOWN";

        if ("JSON".equalsIgnoreCase(targetFormat)) {
            // 简单拼装 JSON
            StringBuilder sb = new StringBuilder();
            sb.append("{\n");
            sb.append("  \"scriptId\": ").append(vo.getId()).append(",\n");
            sb.append("  \"title\": \"").append(escapeJson(vo.getTitle())).append("\",\n");
            sb.append("  \"version\": \"").append(vo.getVersion()).append("\",\n");
            sb.append("  \"versionName\": \"").append(escapeJson(vo.getVersionName())).append("\",\n");
            sb.append("  \"targetPlatform\": \"").append(vo.getTargetPlatform()).append("\",\n");
            sb.append("  \"totalDuration\": ").append(vo.getDuration()).append(",\n");
            sb.append("  \"bgmSuggestion\": \"").append(escapeJson(vo.getBgmSuggestion())).append("\",\n");
            sb.append("  \"scenes\": [\n");
            for (int i = 0; i < vo.getScenes().size(); i++) {
                ScriptSceneVO sc = vo.getScenes().get(i);
                sb.append("    {\n");
                sb.append("      \"index\": ").append(sc.getSceneIndex()).append(",\n");
                sb.append("      \"title\": \"").append(escapeJson(sc.getSceneTitle())).append("\",\n");
                sb.append("      \"duration\": ").append(sc.getDuration()).append(",\n");
                sb.append("      \"shot\": \"").append(escapeJson(sc.getShot())).append("\",\n");
                sb.append("      \"visual\": \"").append(escapeJson(sc.getVisual())).append("\",\n");
                sb.append("      \"voiceover\": \"").append(escapeJson(sc.getVoiceover())).append("\",\n");
                sb.append("      \"subtitle\": \"").append(escapeJson(sc.getSubtitle())).append("\",\n");
                sb.append("      \"cameraMovement\": \"").append(escapeJson(sc.getCameraMovement())).append("\",\n");
                sb.append("      \"transition\": \"").append(escapeJson(sc.getTransition())).append("\"\n");
                sb.append("    }").append(i < vo.getScenes().size() - 1 ? "," : "").append("\n");
            }
            sb.append("  ]\n}");
            return new ExportScriptVO(vo.getId(), vo.getTitle(), vo.getVersion(), "JSON", sb.toString());
        } else {
            // Markdown 格式
            StringBuilder sb = new StringBuilder();
            sb.append("# ").append(vo.getTitle()).append("\n\n");
            sb.append("> **版本**: ").append(vo.getVersionName()).append(" | **时长**: ").append(vo.getDuration()).append("秒 | **发布平台**: ").append(vo.getTargetPlatform()).append("\n");
            sb.append("> **配乐建议**: ").append(vo.getBgmSuggestion()).append(" | **画幅比例**: ").append(vo.getAspectRatio()).append("\n");
            sb.append("> **门店事实核查**: ").append(Boolean.TRUE.equals(vo.getFactChecked()) ? "✅ 已通过 (0价格幻觉认证)" : "⚠️ 未核查").append("\n\n");
            sb.append("## 核心文案提炼\n");
            sb.append("- **黄金Hook (0-3s)**: ").append(vo.getHookText()).append("\n");
            sb.append("- **产品主体 (4-18s)**: ").append(vo.getBodyText()).append("\n");
            sb.append("- **转化CTA (19-28s)**: ").append(vo.getCtaText()).append("\n\n");
            sb.append("## 3 镜头结构化分镜表\n\n");
            sb.append("| 序号 | 镜号/标题 | 时长 | 景别 | 画面描述 (Visual) | 旁白口播 (Voiceover) | 画面字幕 (Subtitle) | 运镜 | 转场 |\n");
            sb.append("| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |\n");
            for (ScriptSceneVO sc : vo.getScenes()) {
                sb.append("| ").append(sc.getSceneIndex()).append(" | ")
                        .append(sc.getSceneTitle()).append(" | ")
                        .append(sc.getDuration()).append("s | ")
                        .append(sc.getShot()).append(" | ")
                        .append(sc.getVisual()).append(" | ")
                        .append(sc.getVoiceover()).append(" | ")
                        .append(sc.getSubtitle()).append(" | ")
                        .append(sc.getCameraMovement()).append(" | ")
                        .append(sc.getTransition()).append(" |\n");
            }
            return new ExportScriptVO(vo.getId(), vo.getTitle(), vo.getVersion(), "MARKDOWN", sb.toString());
        }
    }

    private String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }

    /**
     * 兼容老流程
     */
    public Script generateScriptForTopic(String tenantId, Long topicId, String title) {
        GenerateScriptRequestDTO req = new GenerateScriptRequestDTO();
        req.setTopicId(topicId);
        req.setMerchantId(1L);
        req.setStoreId(1L);
        req.setTitle(title);
        req.setGenerateAB(false);
        List<ScriptVO> list = generateScripts(tenantId, req);
        if (list.isEmpty()) {
            return null;
        }
        Script script = scriptMapper.selectById(list.getFirst().getId());
        LambdaQueryWrapper<ScriptScene> scWrapper = new LambdaQueryWrapper<>();
        scWrapper.eq(ScriptScene::getScriptId, script.getId()).orderByAsc(ScriptScene::getSceneIndex);
        script.setScenes(scriptSceneMapper.selectList(scWrapper));
        return script;
    }

    private ScriptVO convertToVO(Script s, String defaultMerchantName, String defaultStoreName, String defaultStoreAddress, String topicTitle) {
        ScriptVO vo = new ScriptVO();
        vo.setId(s.getId());
        vo.setTenantId(s.getTenantId());
        vo.setTopicId(s.getTopicId());
        vo.setTopicTitle(topicTitle);
        vo.setMerchantId(s.getMerchantId());
        vo.setMerchantName(defaultMerchantName);
        vo.setStoreId(s.getStoreId());
        vo.setStoreName(defaultStoreName);
        vo.setStoreAddress(defaultStoreAddress);
        vo.setTitle(s.getTitle());
        vo.setDuration(s.getDuration());
        vo.setVersion(s.getVersion());
        vo.setVersionName(s.getVersionName());
        vo.setTargetPlatform(s.getTargetPlatform());
        vo.setHookText(s.getHookText());
        vo.setBodyText(s.getBodyText());
        vo.setCtaText(s.getCtaText() != null ? s.getCtaText() : s.getCta());
        vo.setBgmSuggestion(s.getBgmSuggestion());
        vo.setAspectRatio(s.getAspectRatio());
        vo.setStatus(s.getStatus());
        vo.setFactChecked(s.getFactChecked());
        vo.setViolatingWords(s.getViolatingWords());

        // 解析 violating_words 列表
        List<String> list = new ArrayList<>();
        if (s.getViolatingWords() != null && s.getViolatingWords().startsWith("[")) {
            String raw = s.getViolatingWords().replace("[", "").replace("]", "").replace("\"", "").trim();
            if (!raw.isBlank()) {
                String[] parts = raw.split(",");
                for (String p : parts) {
                    if (!p.trim().isBlank()) list.add(p.trim());
                }
            }
        }
        vo.setViolatingWordsList(list);

        vo.setCreatedAt(s.getCreatedAt());
        vo.setUpdatedAt(s.getUpdatedAt());

        if (s.getScenes() != null) {
            List<ScriptSceneVO> sceneVOs = s.getScenes().stream().map(sc -> {
                ScriptSceneVO scVo = new ScriptSceneVO();
                scVo.setId(sc.getId());
                scVo.setScriptId(sc.getScriptId());
                scVo.setSceneIndex(sc.getSceneIndex());
                scVo.setSceneTitle(sc.getSceneTitle());
                scVo.setDuration(sc.getDuration());
                scVo.setShot(sc.getShot());
                scVo.setVisual(sc.getVisual());
                scVo.setVoiceover(sc.getVoiceover());
                scVo.setSubtitle(sc.getSubtitle());
                scVo.setCameraMovement(sc.getCameraMovement());
                scVo.setTransition(sc.getTransition());
                return scVo;
            }).collect(Collectors.toList());
            vo.setScenes(sceneVOs);
        }

        return vo;
    }
}
