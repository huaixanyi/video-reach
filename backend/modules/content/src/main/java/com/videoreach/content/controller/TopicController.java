package com.videoreach.content.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.content.application.TopicApplicationService;
import com.videoreach.content.dto.GenerateTopicRequestDTO;
import com.videoreach.content.dto.ScheduleTopicDTO;
import com.videoreach.content.dto.TopicCalendarVO;
import com.videoreach.content.dto.TopicVO;
import jakarta.validation.Valid;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 03. AI 选题策划子系统 REST 控制器
 */
@RestController
@RequestMapping("/api/v1/content/topics")
public class TopicController {

    private final TopicApplicationService topicService;

    public TopicController(TopicApplicationService topicService) {
        this.topicService = topicService;
    }

    private String resolveTenantId(String headerTenantId) {
        String ctxTenant = TenantContext.getTenantId();
        if (StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        return StringUtils.hasText(headerTenantId) ? headerTenantId : (StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default");
    }

    /**
     * 1. AI 选题一键智能生成 (结合商户经营事实 + 行业 RAG 知识库 + 4大策略)
     */
    @PostMapping("/generate")
    public Result<List<TopicVO>> generateTopics(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody GenerateTopicRequestDTO dto) {
        return Result.success(topicService.generateTopics(resolveTenantId(tenantId), dto));
    }

    /**
     * 2. 查询选题列表 (支持状态、策略分类、发布平台过滤)
     */
    @GetMapping
    public Result<List<TopicVO>> listTopics(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "topicType", required = false) String topicType,
            @RequestParam(value = "platform", required = false) String platform) {
        return Result.success(topicService.listTopics(resolveTenantId(tenantId), merchantId, status, topicType, platform));
    }

    /**
     * 3. 选题排期设置 (指定发布日期时间与目标社媒平台)
     */
    @PutMapping("/{id}/schedule")
    public Result<TopicVO> scheduleTopic(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @Valid @RequestBody ScheduleTopicDTO dto) {
        return Result.success(topicService.scheduleTopic(resolveTenantId(tenantId), id, dto));
    }

    /**
     * 4. 选题状态流转变更 (DRAFT -> APPROVED -> SCHEDULED -> SCRIPT_GENERATED -> PUBLISHED)
     */
    @PutMapping("/{id}/status")
    public Result<TopicVO> updateStatus(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @RequestParam("status") String status) {
        return Result.success(topicService.updateTopicStatus(resolveTenantId(tenantId), id, status));
    }

    /**
     * 5. 获取发布日历看板视图 (周度/月度排期概览)
     */
    @GetMapping("/calendar")
    public Result<List<TopicCalendarVO>> getCalendar(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestParam(value = "days", defaultValue = "14") int days) {
        return Result.success(topicService.getCalendarPlan(resolveTenantId(tenantId), merchantId, days));
    }
}
