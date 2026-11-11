package com.videoreach.crm.application;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.crm.domain.CaptureRule;
import com.videoreach.crm.domain.FollowUpRecord;
import com.videoreach.crm.domain.Lead;
import com.videoreach.crm.dto.*;
import com.videoreach.crm.repository.CaptureRuleMapper;
import com.videoreach.crm.repository.FollowUpRecordMapper;
import com.videoreach.crm.repository.LeadMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CrmApplicationService {

    private final LeadMapper leadMapper;
    private final FollowUpRecordMapper followUpRecordMapper;
    private final CaptureRuleMapper captureRuleMapper;

    public CrmApplicationService(
            LeadMapper leadMapper,
            FollowUpRecordMapper followUpRecordMapper,
            CaptureRuleMapper captureRuleMapper) {
        this.leadMapper = leadMapper;
        this.followUpRecordMapper = followUpRecordMapper;
        this.captureRuleMapper = captureRuleMapper;
    }

    /**
     * 11.0 获取 CRM 获客线索大盘 KPI 看板
     */
    public CrmOverviewVO getOverview(Long merchantId) {
        if (merchantId == null) {
            merchantId = 1L;
        }

        List<Lead> leads = leadMapper.selectList(
                new LambdaQueryWrapper<Lead>().eq(Lead::getMerchantId, merchantId)
        );

        CrmOverviewVO vo = new CrmOverviewVO();
        vo.setTotalLeads(leads.size());

        int newCount = 0;
        int contactedCount = 0;
        int reservedCount = 0;
        int wonCount = 0;
        int highIntentCount = 0;

        for (Lead lead : leads) {
            String status = lead.getStatus() != null ? lead.getStatus().toUpperCase() : "NEW";
            switch (status) {
                case "NEW" -> newCount++;
                case "CONTACTED" -> contactedCount++;
                case "RESERVED" -> reservedCount++;
                case "VISITED", "WON" -> wonCount++;
            }
            if ("HIGH".equalsIgnoreCase(lead.getIntentLevel())) {
                highIntentCount++;
            }
        }

        vo.setNewLeads(newCount);
        vo.setContactedLeads(contactedCount);
        vo.setReservedLeads(reservedCount);
        vo.setWonLeads(wonCount);

        if (!leads.isEmpty()) {
            BigDecimal highRate = BigDecimal.valueOf(highIntentCount)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(leads.size()), 1, RoundingMode.HALF_UP);
            vo.setHighIntentRate(highRate);

            // 到店成交转化率 = (RESERVED + WON + VISITED) / total
            int totalConverted = reservedCount + wonCount;
            BigDecimal convRate = BigDecimal.valueOf(totalConverted)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(BigDecimal.valueOf(leads.size()), 1, RoundingMode.HALF_UP);
            vo.setConversionRate(convRate);
        } else {
            vo.setHighIntentRate(BigDecimal.ZERO);
            vo.setConversionRate(BigDecimal.ZERO);
        }

        vo.setAvgResponseMinutes("8.5 分钟");
        return vo;
    }

    /**
     * 11.1 查询客户线索列表（多维组合筛选）
     */
    public List<LeadVO> listLeads(Long merchantId, String status, String intentLevel, String channel, String keyword) {
        if (merchantId == null) {
            merchantId = 1L;
        }

        LambdaQueryWrapper<Lead> qw = new LambdaQueryWrapper<Lead>()
                .eq(Lead::getMerchantId, merchantId);

        if (status != null && !status.isEmpty() && !"ALL".equalsIgnoreCase(status)) {
            qw.eq(Lead::getStatus, status.toUpperCase());
        }
        if (intentLevel != null && !intentLevel.isEmpty() && !"ALL".equalsIgnoreCase(intentLevel)) {
            qw.eq(Lead::getIntentLevel, intentLevel.toUpperCase());
        }
        if (channel != null && !channel.isEmpty() && !"ALL".equalsIgnoreCase(channel)) {
            qw.eq(Lead::getChannel, channel.toUpperCase());
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            String kw = keyword.trim();
            qw.and(wrapper -> wrapper
                    .like(Lead::getCustomerName, kw)
                    .or().like(Lead::getCustomerPhone, kw)
                    .or().like(Lead::getSourceContent, kw)
                    .or().like(Lead::getIntentTags, kw)
            );
        }

        qw.orderByDesc(Lead::getCreatedAt);

        List<Lead> list = leadMapper.selectList(qw);
        return list.stream().map(this::toLeadVO).collect(Collectors.toList());
    }

    /**
     * 11.1 查询线索详情
     */
    public LeadVO getLeadById(Long id) {
        Lead lead = leadMapper.selectById(id);
        if (lead == null) {
            throw new IllegalArgumentException("线索不存在: " + id);
        }
        return toLeadVO(lead);
    }

    /**
     * 11.2 查询线索跟进轨迹审计时间轴
     */
    public List<FollowUpRecordVO> getFollowUpRecords(Long leadId) {
        List<FollowUpRecord> list = followUpRecordMapper.selectList(
                new LambdaQueryWrapper<FollowUpRecord>()
                        .eq(FollowUpRecord::getLeadId, leadId)
                        .orderByAsc(FollowUpRecord::getCreatedAt)
        );
        return list.stream().map(this::toFollowUpRecordVO).collect(Collectors.toList());
    }

    /**
     * 11.3 添加跟进记录并流转线索状态
     */
    @Transactional(rollbackFor = Exception.class)
    public LeadVO addFollowUp(Long leadId, CreateFollowUpDTO dto) {
        Lead lead = leadMapper.selectById(leadId);
        if (lead == null) {
            throw new IllegalArgumentException("线索不存在: " + leadId);
        }

        String prevStatus = lead.getStatus();
        String nextStatus = dto.getNextStatus().toUpperCase();

        lead.setStatus(nextStatus);
        lead.setLastFollowUpTime(LocalDateTime.now());
        if (dto.getReservedTime() != null) {
            lead.setReservedTime(dto.getReservedTime());
        }
        lead.setUpdatedAt(LocalDateTime.now());
        leadMapper.updateById(lead);

        // 插入跟进记录
        FollowUpRecord record = new FollowUpRecord();
        record.setLeadId(leadId);
        record.setOperatorName(dto.getOperatorName());
        record.setFollowType(dto.getFollowType().toUpperCase());
        record.setContent(dto.getContent());
        record.setPrevStatus(prevStatus);
        record.setNextStatus(nextStatus);
        record.setCreatedAt(LocalDateTime.now());
        followUpRecordMapper.insert(record);

        return toLeadVO(lead);
    }

    /**
     * 11.3 指派线索至物理门店与专属顾问
     */
    @Transactional(rollbackFor = Exception.class)
    public LeadVO assignLead(Long leadId, AssignLeadDTO dto) {
        Lead lead = leadMapper.selectById(leadId);
        if (lead == null) {
            throw new IllegalArgumentException("线索不存在: " + leadId);
        }

        lead.setStoreId(dto.getStoreId());
        if (dto.getStoreName() != null) {
            lead.setStoreName(dto.getStoreName());
        }
        if (dto.getAssignedStaff() != null) {
            lead.setAssignedStaff(dto.getAssignedStaff());
        }
        lead.setUpdatedAt(LocalDateTime.now());
        leadMapper.updateById(lead);

        // 插入系统自动流转记录
        FollowUpRecord record = new FollowUpRecord();
        record.setLeadId(leadId);
        record.setOperatorName("系统自动路由");
        record.setFollowType("SYSTEM");
        record.setContent("线索已基于商圈距离就近指派至【" + lead.getStoreName() + "】，专属顾问：" + lead.getAssignedStaff());
        record.setPrevStatus(lead.getStatus());
        record.setNextStatus(lead.getStatus());
        record.setCreatedAt(LocalDateTime.now());
        followUpRecordMapper.insert(record);

        return toLeadVO(lead);
    }

    /**
     * 11.2 查询多渠道意向捕获规则
     */
    public List<CaptureRuleVO> listCaptureRules(Long merchantId) {
        if (merchantId == null) {
            merchantId = 1L;
        }
        List<CaptureRule> list = captureRuleMapper.selectList(
                new LambdaQueryWrapper<CaptureRule>()
                        .eq(CaptureRule::getMerchantId, merchantId)
                        .orderByDesc(CaptureRule::getCreatedAt)
        );
        return list.stream().map(this::toCaptureRuleVO).collect(Collectors.toList());
    }

    /**
     * 11.1 模拟公域评论实时意向抓取与 AI 清洗打标
     */
    @Transactional(rollbackFor = Exception.class)
    public LeadVO simulateCapture(Long merchantId, SimulateCaptureDTO dto) {
        if (merchantId == null) {
            merchantId = 1L;
        }

        String content = dto.getContent();
        List<CaptureRule> rules = captureRuleMapper.selectList(
                new LambdaQueryWrapper<CaptureRule>()
                        .eq(CaptureRule::getMerchantId, merchantId)
                        .eq(CaptureRule::getEnabled, true)
        );

        String intentLevel = "MEDIUM";
        int intentScore = 75;
        Set<String> tagSet = new LinkedHashSet<>();

        for (CaptureRule rule : rules) {
            String[] keywords = rule.getKeywords().split(",");
            for (String kw : keywords) {
                if (content.contains(kw.trim())) {
                    tagSet.add(rule.getAutoTag());
                    if ("HIGH".equalsIgnoreCase(rule.getIntentLevel())) {
                        intentLevel = "HIGH";
                        intentScore = Math.max(intentScore, 90);
                    }
                }
            }
        }

        if (tagSet.isEmpty()) {
            tagSet.add("常规咨询");
            tagSet.add("同城探店");
        }

        Lead lead = new Lead();
        lead.setMerchantId(merchantId);
        lead.setStoreId(1L);
        lead.setStoreName("鹿鸣炭火烤肉 (高新万达旗舰店)");
        lead.setCustomerName(dto.getCustomerName());
        lead.setCustomerAvatar("https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100&h=100&fit=crop&crop=face");
        lead.setCustomerPhone(maskPhone(dto.getCustomerPhone()));
        lead.setChannel(dto.getChannel().toUpperCase());
        lead.setSourceType("COMMENT");
        lead.setSourceContent(dto.getContent());
        lead.setAssociatedVideoId(dto.getVideoId() != null ? dto.getVideoId() : 101L);
        lead.setAssociatedVideoTitle(dto.getVideoTitle() != null ? dto.getVideoTitle() : "【炭火五花肉微距爆汁】人均40+吃到撑的宝藏私房烤肉！");
        lead.setIntentLevel(intentLevel);
        lead.setIntentScore(intentScore);
        lead.setIntentTags(String.join(", ", tagSet));
        lead.setBudget("人均 ¥120~¥160");
        lead.setStatus("NEW");
        lead.setAssignedStaff("高新万达-值班店长");
        lead.setCreatedAt(LocalDateTime.now());
        lead.setUpdatedAt(LocalDateTime.now());

        leadMapper.insert(lead);

        // 初始审计记录
        FollowUpRecord record = new FollowUpRecord();
        record.setLeadId(lead.getId());
        record.setOperatorName("AI意向捕获引擎");
        record.setFollowType("SYSTEM");
        record.setContent("从" + formatChannelName(lead.getChannel()) + "公域评论区自动抓取意向留言，完成智能意向评级(" + intentScore + "分/" + formatIntentLevelName(intentLevel) + ")与就近门店路由派发。");
        record.setPrevStatus(null);
        record.setNextStatus("NEW");
        record.setCreatedAt(LocalDateTime.now());
        followUpRecordMapper.insert(record);

        return toLeadVO(lead);
    }

    // --- VO Converter Methods ---

    private LeadVO toLeadVO(Lead l) {
        LeadVO vo = new LeadVO();
        vo.setId(l.getId());
        vo.setMerchantId(l.getMerchantId());
        vo.setStoreId(l.getStoreId());
        vo.setStoreName(l.getStoreName());
        vo.setCustomerName(l.getCustomerName());
        vo.setCustomerAvatar(l.getCustomerAvatar());
        vo.setCustomerPhone(l.getCustomerPhone());
        vo.setChannel(l.getChannel());
        vo.setSourceType(l.getSourceType());
        vo.setSourceTypeName("DM".equalsIgnoreCase(l.getSourceType()) ? "私信留言" : "视频评论");
        vo.setSourceContent(l.getSourceContent());
        vo.setAssociatedVideoId(l.getAssociatedVideoId());
        vo.setAssociatedVideoTitle(l.getAssociatedVideoTitle());
        vo.setIntentLevel(l.getIntentLevel());
        vo.setIntentLevelName(formatIntentLevelName(l.getIntentLevel()));
        vo.setIntentScore(l.getIntentScore());
        vo.setIntentTags(l.getIntentTags());
        vo.setBudget(l.getBudget());
        vo.setStatus(l.getStatus());
        vo.setStatusName(formatStatusName(l.getStatus()));
        vo.setAssignedStaff(l.getAssignedStaff());
        vo.setReservedTime(l.getReservedTime());
        vo.setLastFollowUpTime(l.getLastFollowUpTime());
        vo.setCreatedAt(l.getCreatedAt());
        return vo;
    }

    private FollowUpRecordVO toFollowUpRecordVO(FollowUpRecord r) {
        FollowUpRecordVO vo = new FollowUpRecordVO();
        vo.setId(r.getId());
        vo.setLeadId(r.getLeadId());
        vo.setOperatorName(r.getOperatorName());
        vo.setFollowType(r.getFollowType());
        vo.setFollowTypeName(formatFollowTypeName(r.getFollowType()));
        vo.setContent(r.getContent());
        vo.setPrevStatus(r.getPrevStatus());
        vo.setNextStatus(r.getNextStatus());
        vo.setNextStatusName(formatStatusName(r.getNextStatus()));
        vo.setCreatedAt(r.getCreatedAt());
        return vo;
    }

    private CaptureRuleVO toCaptureRuleVO(CaptureRule c) {
        CaptureRuleVO vo = new CaptureRuleVO();
        vo.setId(c.getId());
        vo.setMerchantId(c.getMerchantId());
        vo.setRuleName(c.getRuleName());
        vo.setChannel(c.getChannel());
        vo.setKeywords(c.getKeywords());
        vo.setIntentLevel(c.getIntentLevel());
        vo.setIntentLevelName(formatIntentLevelName(c.getIntentLevel()));
        vo.setAutoTag(c.getAutoTag());
        vo.setEnabled(c.getEnabled());
        vo.setCreatedAt(c.getCreatedAt());
        return vo;
    }

    private String formatIntentLevelName(String level) {
        if (level == null) return "未知";
        return switch (level.toUpperCase()) {
            case "HIGH" -> "高意向";
            case "MEDIUM" -> "中意向";
            case "LOW" -> "低意向";
            default -> level;
        };
    }

    private String formatStatusName(String status) {
        if (status == null) return "新线索";
        return switch (status.toUpperCase()) {
            case "NEW" -> "待跟进";
            case "CONTACTED" -> "已联系";
            case "RESERVED" -> "已预约到店";
            case "VISITED" -> "已到店核销";
            case "WON" -> "已成交";
            case "LOST" -> "已流失";
            default -> status;
        };
    }

    private String formatFollowTypeName(String type) {
        if (type == null) return "系统流转";
        return switch (type.toUpperCase()) {
            case "CALL" -> "电话外呼";
            case "WECHAT" -> "企微添加";
            case "DM_REPLY" -> "私信回复";
            case "STORE_VISIT" -> "到店接待";
            case "SYSTEM" -> "系统自动流转";
            default -> type;
        };
    }

    private String formatChannelName(String channel) {
        if (channel == null) return "公域平台";
        return switch (channel.toUpperCase()) {
            case "DOUYIN" -> "抖音同城";
            case "XIAOHONGSHU" -> "小红书";
            case "CHANNELS" -> "微信视频号";
            case "KUAISHOU" -> "快手同城";
            default -> channel;
        };
    }

    private String maskPhone(String phone) {
        if (phone == null || phone.length() < 7) return phone;
        if (phone.length() == 11) {
            return phone.substring(0, 3) + "****" + phone.substring(7);
        }
        return phone;
    }
}
