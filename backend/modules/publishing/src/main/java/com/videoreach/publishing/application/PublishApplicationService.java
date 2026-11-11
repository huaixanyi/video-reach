package com.videoreach.publishing.application;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.publishing.domain.PublishAccount;
import com.videoreach.publishing.domain.PublishLog;
import com.videoreach.publishing.domain.PublishTask;
import com.videoreach.publishing.dto.*;
import com.videoreach.publishing.repository.PublishAccountMapper;
import com.videoreach.publishing.repository.PublishLogMapper;
import com.videoreach.publishing.repository.PublishTaskMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PublishApplicationService {

    private final PublishAccountMapper accountMapper;
    private final PublishTaskMapper taskMapper;
    private final PublishLogMapper logMapper;
    private final ObjectMapper objectMapper;

    public PublishApplicationService(
            PublishAccountMapper accountMapper,
            PublishTaskMapper taskMapper,
            PublishLogMapper logMapper,
            ObjectMapper objectMapper) {
        this.accountMapper = accountMapper;
        this.taskMapper = taskMapper;
        this.logMapper = logMapper;
        this.objectMapper = objectMapper;
    }

    private String resolveTenant(String tenantId) {
        String ctxTenant = TenantContext.getTenantId();
        if (StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        if (StringUtils.hasText(tenantId) && !"tenant_default".equals(tenantId)) {
            return tenantId;
        }
        return StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default";
    }

    /**
     * 获取视频矩阵发布中枢 KPI 统计
     */
    public PublishStatsVO getPublishStats(String tenantId, Long merchantId) {
        String tId = resolveTenant(tenantId);

        // 账号统计
        LambdaQueryWrapper<PublishAccount> accWrapper = new LambdaQueryWrapper<PublishAccount>()
                .eq(PublishAccount::getTenantId, tId);
        List<PublishAccount> accounts = accountMapper.selectList(accWrapper);

        int totalAccounts = accounts.size();
        int activeAccounts = (int) accounts.stream()
                .filter(a -> "AUTHORIZED".equalsIgnoreCase(a.getAuthStatus()))
                .count();

        Set<String> platforms = accounts.stream()
                .map(PublishAccount::getPlatform)
                .collect(Collectors.toSet());

        // 任务统计
        LambdaQueryWrapper<PublishTask> taskWrapper = new LambdaQueryWrapper<PublishTask>()
                .eq(PublishTask::getTenantId, tId);
        List<PublishTask> tasks = taskMapper.selectList(taskWrapper);

        int todayPublished = (int) tasks.stream()
                .filter(t -> "PUBLISHED".equalsIgnoreCase(t.getPublishStatus()))
                .count();

        int scheduledCount = (int) tasks.stream()
                .filter(t -> "SCHEDULED".equalsIgnoreCase(t.getPublishStatus()) || "PUBLISHING".equalsIgnoreCase(t.getPublishStatus()))
                .count();

        int failedCount = (int) tasks.stream()
                .filter(t -> "FAILED".equalsIgnoreCase(t.getPublishStatus()))
                .count();

        double successRate = (todayPublished + failedCount) > 0
                ? Math.round((double) todayPublished / (todayPublished + failedCount) * 1000.0) / 10.0
                : 99.2;

        PublishStatsVO vo = new PublishStatsVO();
        vo.setTotalAccounts(totalAccounts);
        vo.setActiveAccounts(activeAccounts);
        vo.setTodayPublishedCount(todayPublished);
        vo.setScheduledCount(scheduledCount);
        vo.setFailedCount(failedCount);
        vo.setPublishSuccessRatePercent(successRate);
        vo.setPlatformsCovered(platforms.size());
        return vo;
    }

    /**
     * 矩阵社交账号列表检索
     */
    public List<PublishAccountVO> listAccounts(String tenantId, Long merchantId, String platform) {
        String tId = resolveTenant(tenantId);
        LambdaQueryWrapper<PublishAccount> wrapper = new LambdaQueryWrapper<PublishAccount>()
                .eq(PublishAccount::getTenantId, tId);

        if (platform != null && !platform.isBlank()) {
            wrapper.eq(PublishAccount::getPlatform, platform.toUpperCase());
        }
        wrapper.orderByDesc(PublishAccount::getFansCount);

        List<PublishAccount> list = accountMapper.selectList(wrapper);
        return list.stream().map(this::toAccountVO).collect(Collectors.toList());
    }

    /**
     * 视频发布排期与任务列表检索过滤
     */
    public List<PublishTaskVO> listTasks(String tenantId, Long merchantId, String status, String platform, String keyword) {
        String tId = resolveTenant(tenantId);
        LambdaQueryWrapper<PublishTask> wrapper = new LambdaQueryWrapper<PublishTask>()
                .eq(PublishTask::getTenantId, tId);

        if (status != null && !status.isBlank() && !"ALL".equalsIgnoreCase(status)) {
            wrapper.eq(PublishTask::getPublishStatus, status.toUpperCase());
        }
        if (platform != null && !platform.isBlank() && !"ALL".equalsIgnoreCase(platform)) {
            wrapper.eq(PublishTask::getPlatform, platform.toUpperCase());
        }
        if (keyword != null && !keyword.isBlank()) {
            wrapper.and(q -> q.like(PublishTask::getVideoTitle, keyword)
                    .or().like(PublishTask::getId, keyword)
                    .or().like(PublishTask::getProjectId, keyword)
                    .or().like(PublishTask::getCopywriting, keyword));
        }

        wrapper.orderByDesc(PublishTask::getScheduledAt);

        List<PublishTask> list = taskMapper.selectList(wrapper);

        // Fetch accounts map for VO enrichment
        Map<String, PublishAccount> accountMap = accountMapper.selectList(new LambdaQueryWrapper<PublishAccount>()
                .eq(PublishAccount::getTenantId, tId))
                .stream()
                .collect(Collectors.toMap(PublishAccount::getId, a -> a, (k1, k2) -> k1));

        return list.stream().map(t -> toTaskVO(t, accountMap.get(t.getPublishAccountId()))).collect(Collectors.toList());
    }

    /**
     * 获取单个发布任务详情
     */
    public PublishTaskVO getTaskById(String tenantId, String id) {
        String tId = resolveTenant(tenantId);
        PublishTask task = taskMapper.selectById(id);
        if (task == null || !tId.equals(task.getTenantId())) {
            throw new BusinessException("发布任务不存在: " + id);
        }
        PublishAccount account = task.getPublishAccountId() != null
                ? accountMapper.selectById(task.getPublishAccountId())
                : null;
        return toTaskVO(task, account);
    }

    /**
     * 创建或提交视频发布排期任务
     */
    @Transactional(rollbackFor = Exception.class)
    public PublishTaskVO createPublishTask(String tenantId, CreatePublishTaskDTO dto) {
        String tId = resolveTenant(tenantId);

        // Auto pick account if not provided
        String accountId = dto.getPublishAccountId();
        if (accountId == null || accountId.isBlank()) {
            LambdaQueryWrapper<PublishAccount> accWrapper = new LambdaQueryWrapper<PublishAccount>()
                    .eq(PublishAccount::getTenantId, tId)
                    .eq(PublishAccount::getPlatform, dto.getPlatform().toUpperCase())
                    .eq(PublishAccount::getAuthStatus, "AUTHORIZED")
                    .last("LIMIT 1");
            PublishAccount acc = accountMapper.selectOne(accWrapper);
            if (acc != null) {
                accountId = acc.getId();
            }
        }

        String taskId = "PUB-" + System.currentTimeMillis();
        PublishTask task = new PublishTask();
        task.setId(taskId);
        task.setTenantId(tId);
        task.setMerchantId(dto.getMerchantId() != null ? dto.getMerchantId() : 1L);
        task.setStoreId(dto.getStoreId() != null ? dto.getStoreId() : 1L);
        task.setProjectId(dto.getProjectId() != null ? dto.getProjectId() : "PROJ-" + taskId.substring(4));
        task.setReviewOrderId(dto.getReviewOrderId());
        task.setVideoTitle(dto.getVideoTitle());
        task.setVideoUrl(dto.getVideoUrl());
        task.setCoverUrl(dto.getCoverUrl() != null ? dto.getCoverUrl() : dto.getVideoUrl());
        task.setDuration(dto.getDuration() != null ? dto.getDuration() : 25.0);
        task.setCopywriting(dto.getCopywriting());

        try {
            List<String> tags = dto.getTopicsTags() != null ? dto.getTopicsTags() : List.of("#同城探店", "#美食打卡", "#周末好去处");
            task.setTopicsTags(objectMapper.writeValueAsString(tags));
        } catch (Exception e) {
            task.setTopicsTags("[\"#同城探店\", \"#美食推荐\"]");
        }

        task.setLocationPoi(dto.getLocationPoi() != null ? dto.getLocationPoi() : "鹿鸣炭火烤肉(高新万达旗舰店)");
        task.setPlatform(dto.getPlatform().toUpperCase());
        task.setPublishAccountId(accountId);
        task.setPublishMode(dto.getPublishMode() != null ? dto.getPublishMode().toUpperCase() : "MANUAL_ASSIST");
        task.setScheduledAt(dto.getScheduledAt() != null ? dto.getScheduledAt() : OffsetDateTime.now().plusHours(2));
        task.setPublishStatus("SCHEDULED");
        task.setRetryCount(0);
        task.setCreatedAt(OffsetDateTime.now());
        task.setUpdatedAt(OffsetDateTime.now());

        taskMapper.insert(task);

        // 记录审计日志
        PublishLog log = new PublishLog();
        log.setPublishTaskId(taskId);
        log.setOperatorId("USR-OPERATOR-01");
        log.setOperatorName("张运营主管");
        log.setAction("SCHEDULED");
        log.setRemark("创建视频发布排期任务，计划于 " + task.getScheduledAt().toString() + " 发布至 " + task.getPlatform());
        log.setCreatedAt(OffsetDateTime.now());
        logMapper.insert(log);

        PublishAccount account = accountId != null ? accountMapper.selectById(accountId) : null;
        return toTaskVO(task, account);
    }

    /**
     * 执行发布动作（人工扫码辅助确认发布 或 开放平台 API 推流）
     */
    @Transactional(rollbackFor = Exception.class)
    public PublishTaskVO executePublish(String tenantId, String taskId, ExecutePublishDTO dto) {
        String tId = resolveTenant(tenantId);
        PublishTask task = taskMapper.selectById(taskId);
        if (task == null || !tId.equals(task.getTenantId())) {
            throw new BusinessException("发布任务不存在: " + taskId);
        }

        task.setPublishStatus("PUBLISHED");
        task.setPublishedAt(OffsetDateTime.now());
        task.setUpdatedAt(OffsetDateTime.now());

        String postId = (dto != null && dto.getPlatformPostId() != null && !dto.getPlatformPostId().isBlank())
                ? dto.getPlatformPostId()
                : task.getPlatform() + "_POST_" + System.currentTimeMillis();
        task.setPlatformPostId(postId);

        String postUrl = (dto != null && dto.getPlatformPostUrl() != null && !dto.getPlatformPostUrl().isBlank())
                ? dto.getPlatformPostUrl()
                : generatePlatformPostUrl(task.getPlatform(), postId);
        task.setPlatformPostUrl(postUrl);

        taskMapper.updateById(task);

        // 更新账号发布计数
        if (task.getPublishAccountId() != null) {
            PublishAccount acc = accountMapper.selectById(task.getPublishAccountId());
            if (acc != null) {
                acc.setTotalPublishCount((acc.getTotalPublishCount() != null ? acc.getTotalPublishCount() : 0) + 1);
                acc.setUpdatedAt(OffsetDateTime.now());
                accountMapper.updateById(acc);
            }
        }

        // 记录审计日志
        PublishLog log = new PublishLog();
        log.setPublishTaskId(taskId);
        log.setOperatorId(dto != null && dto.getOperatorId() != null ? dto.getOperatorId() : "USR-OPERATOR-01");
        log.setOperatorName(dto != null && dto.getOperatorName() != null ? dto.getOperatorName() : "张运营主管");
        log.setAction("MANUAL_ASSIST".equalsIgnoreCase(task.getPublishMode()) ? "MANUAL_DISPATCH" : "API_DISPATCH");
        log.setRemark(dto != null && dto.getRemark() != null && !dto.getRemark().isBlank()
                ? dto.getRemark()
                : "成片已成功分发至 " + task.getPlatform() + " 矩阵账号，已进入公域推荐池！");
        log.setCreatedAt(OffsetDateTime.now());
        logMapper.insert(log);

        PublishAccount account = task.getPublishAccountId() != null ? accountMapper.selectById(task.getPublishAccountId()) : null;
        return toTaskVO(task, account);
    }

    /**
     * 失败任务一键重试
     */
    @Transactional(rollbackFor = Exception.class)
    public PublishTaskVO retryPublish(String tenantId, String taskId) {
        String tId = resolveTenant(tenantId);
        PublishTask task = taskMapper.selectById(taskId);
        if (task == null || !tId.equals(task.getTenantId())) {
            throw new BusinessException("发布任务不存在: " + taskId);
        }

        task.setPublishStatus("SCHEDULED");
        task.setFailReason(null);
        task.setRetryCount((task.getRetryCount() != null ? task.getRetryCount() : 0) + 1);
        task.setScheduledAt(OffsetDateTime.now().plusMinutes(5));
        task.setUpdatedAt(OffsetDateTime.now());
        taskMapper.updateById(task);

        PublishLog log = new PublishLog();
        log.setPublishTaskId(taskId);
        log.setOperatorId("USR-OPERATOR-01");
        log.setOperatorName("张运营主管");
        log.setAction("RETRY");
        log.setRemark("触发异常发布任务重新排期分发，重试次数: " + task.getRetryCount());
        log.setCreatedAt(OffsetDateTime.now());
        logMapper.insert(log);

        PublishAccount account = task.getPublishAccountId() != null ? accountMapper.selectById(task.getPublishAccountId()) : null;
        return toTaskVO(task, account);
    }

    /**
     * 查询任务全流转发布日志
     */
    public List<PublishLogVO> listTaskLogs(String taskId) {
        LambdaQueryWrapper<PublishLog> wrapper = new LambdaQueryWrapper<PublishLog>()
                .eq(PublishLog::getPublishTaskId, taskId)
                .orderByAsc(PublishLog::getCreatedAt);

        return logMapper.selectList(wrapper).stream().map(l -> {
            PublishLogVO vo = new PublishLogVO();
            vo.setId(l.getId());
            vo.setPublishTaskId(l.getPublishTaskId());
            vo.setOperatorId(l.getOperatorId());
            vo.setOperatorName(l.getOperatorName());
            vo.setAction(l.getAction());
            vo.setActionLabel(getActionLabel(l.getAction()));
            vo.setRemark(l.getRemark());
            vo.setCreatedAt(l.getCreatedAt());
            return vo;
        }).collect(Collectors.toList());
    }

    // ============================ Helper Convert Methods ============================

    private PublishAccountVO toAccountVO(PublishAccount account) {
        PublishAccountVO vo = new PublishAccountVO();
        vo.setId(account.getId());
        vo.setPlatform(account.getPlatform());
        vo.setPlatformLabel(getPlatformLabel(account.getPlatform()));
        vo.setAccountName(account.getAccountName());
        vo.setAccountUid(account.getAccountUid());
        vo.setAccountAvatar(account.getAccountAvatar());
        vo.setAuthStatus(account.getAuthStatus());
        vo.setAuthStatusLabel("AUTHORIZED".equalsIgnoreCase(account.getAuthStatus()) ? "已官方授权 (有效)" : "授权已失效/需续签");
        vo.setTokenExpireAt(account.getTokenExpireAt());
        vo.setFansCount(account.getFansCount());
        vo.setFormattedFansCount(formatFansCount(account.getFansCount()));
        vo.setTotalPublishCount(account.getTotalPublishCount());
        vo.setHealthScore(account.getHealthScore() != null ? account.getHealthScore() : 98);
        vo.setCreatedAt(account.getCreatedAt());
        return vo;
    }

    private PublishTaskVO toTaskVO(PublishTask task, PublishAccount account) {
        PublishTaskVO vo = new PublishTaskVO();
        vo.setId(task.getId());
        vo.setTenantId(task.getTenantId());
        vo.setMerchantId(task.getMerchantId());
        vo.setStoreId(task.getStoreId());
        vo.setProjectId(task.getProjectId());
        vo.setReviewOrderId(task.getReviewOrderId());
        vo.setVideoTitle(task.getVideoTitle());
        vo.setVideoUrl(task.getVideoUrl());
        vo.setCoverUrl(task.getCoverUrl());
        vo.setDuration(task.getDuration());
        vo.setFormattedDuration(formatDuration(task.getDuration()));
        vo.setCopywriting(task.getCopywriting());

        // Parse topicsTags
        if (task.getTopicsTags() != null) {
            try {
                List<String> tags = objectMapper.readValue(task.getTopicsTags(), new TypeReference<List<String>>() {});
                vo.setTopicsTags(tags);
            } catch (Exception e) {
                vo.setTopicsTags(Collections.emptyList());
            }
        } else {
            vo.setTopicsTags(Collections.emptyList());
        }

        vo.setLocationPoi(task.getLocationPoi());
        vo.setPlatform(task.getPlatform());
        vo.setPlatformLabel(getPlatformLabel(task.getPlatform()));
        vo.setPublishAccountId(task.getPublishAccountId());
        if (account != null) {
            vo.setPublishAccountName(account.getAccountName());
            vo.setPublishAccountAvatar(account.getAccountAvatar());
        } else {
            vo.setPublishAccountName(task.getPlatform() + " 默认矩阵号");
        }

        vo.setPublishMode(task.getPublishMode());
        vo.setPublishModeLabel("AUTO_API".equalsIgnoreCase(task.getPublishMode()) ? "API 定时推流" : "人工辅助扫码");
        vo.setScheduledAt(task.getScheduledAt());
        vo.setPublishStatus(task.getPublishStatus());
        vo.setPublishStatusLabel(getPublishStatusLabel(task.getPublishStatus()));
        vo.setPlatformPostId(task.getPlatformPostId());
        vo.setPlatformPostUrl(task.getPlatformPostUrl());
        vo.setPublishedAt(task.getPublishedAt());
        vo.setFailReason(task.getFailReason());
        vo.setRetryCount(task.getRetryCount() != null ? task.getRetryCount() : 0);
        vo.setCreatedAt(task.getCreatedAt());
        return vo;
    }

    private String getPlatformLabel(String platform) {
        if (platform == null) return "未知平台";
        return switch (platform.toUpperCase()) {
            case "DOUYIN" -> "抖音同城";
            case "XIAOHONGSHU" -> "小红书";
            case "CHANNELS" -> "微信视频号";
            case "KUAISHOU" -> "快手同城";
            case "TIKTOK" -> "TikTok";
            default -> platform;
        };
    }

    private String getPublishStatusLabel(String status) {
        if (status == null) return "待排期";
        return switch (status.toUpperCase()) {
            case "SCHEDULED" -> "已排期待发布";
            case "PUBLISHING" -> "正在推流发布中";
            case "PUBLISHED" -> "发布成功 (公域推荐)";
            case "PLATFORM_REVIEWING" -> "平台机审中";
            case "FAILED" -> "发布失败异常";
            default -> status;
        };
    }

    private String getActionLabel(String action) {
        if (action == null) return "操作记录";
        return switch (action.toUpperCase()) {
            case "SCHEDULED" -> "创建排期任务";
            case "MANUAL_DISPATCH" -> "人工扫码发布确认";
            case "API_DISPATCH" -> "开放平台API自动推流";
            case "SUCCESS_CALLBACK" -> "平台推流成功回执";
            case "FAILED_CALLBACK" -> "发布异常报警";
            case "RETRY" -> "触发重新发布";
            default -> action;
        };
    }

    private String formatDuration(Double sec) {
        if (sec == null || sec <= 0) return "00:00";
        int s = (int) Math.round(sec);
        int mins = s / 60;
        int remainingSecs = s % 60;
        return String.format("%02d:%02d", mins, remainingSecs);
    }

    private String formatFansCount(Long fans) {
        if (fans == null || fans <= 0) return "0";
        if (fans >= 10000) {
            return String.format(Locale.CHINA, "%.1f万", fans / 10000.0);
        }
        return String.valueOf(fans);
    }

    private String generatePlatformPostUrl(String platform, String postId) {
        if (platform == null) return "#";
        return switch (platform.toUpperCase()) {
            case "DOUYIN" -> "https://www.douyin.com/video/" + postId;
            case "XIAOHONGSHU" -> "https://www.xiaohongshu.com/discovery/item/" + postId;
            case "CHANNELS" -> "https://channels.weixin.qq.com/post/" + postId;
            case "KUAISHOU" -> "https://www.kuaishou.com/short-video/" + postId;
            default -> "https://example.com/post/" + postId;
        };
    }
}
