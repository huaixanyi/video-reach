package com.videoreach.publishing.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.publishing.application.PublishApplicationService;
import com.videoreach.publishing.dto.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/publishing")
public class PublishingController {

    private final PublishApplicationService publishApplicationService;

    public PublishingController(PublishApplicationService publishApplicationService) {
        this.publishApplicationService = publishApplicationService;
    }

    /**
     * 视频矩阵发布中枢 KPI 看板统计
     */
    @GetMapping("/stats")
    public Result<PublishStatsVO> getStats(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(publishApplicationService.getPublishStats(tenantId, merchantId));
    }

    /**
     * 矩阵社交平台授权账号列表
     */
    @GetMapping("/accounts")
    public Result<List<PublishAccountVO>> listAccounts(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "platform", required = false) String platform) {
        return Result.success(publishApplicationService.listAccounts(tenantId, merchantId, platform));
    }

    /**
     * 视频发布排期与任务列表检索
     */
    @GetMapping("/tasks")
    public Result<List<PublishTaskVO>> listTasks(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "platform", required = false) String platform,
            @RequestParam(name = "keyword", required = false) String keyword) {
        return Result.success(publishApplicationService.listTasks(tenantId, merchantId, status, platform, keyword));
    }

    /**
     * 获取单个发布任务详情
     */
    @GetMapping("/tasks/{id}")
    public Result<PublishTaskVO> getTaskById(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        return Result.success(publishApplicationService.getTaskById(tenantId, id));
    }

    /**
     * 新增视频发布排期任务
     */
    @PostMapping("/tasks")
    public Result<PublishTaskVO> createPublishTask(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody CreatePublishTaskDTO dto) {
        return Result.success(publishApplicationService.createPublishTask(tenantId, dto));
    }

    /**
     * 立即执行发布分发（人工扫码发布确认 或 开放平台 API 推流）
     */
    @PostMapping("/tasks/{id}/dispatch")
    public Result<PublishTaskVO> dispatchPublishTask(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id,
            @RequestBody(required = false) ExecutePublishDTO dto) {
        return Result.success(publishApplicationService.executePublish(tenantId, id, dto));
    }

    /**
     * 失败发布任务一键重试
     */
    @PostMapping("/tasks/{id}/retry")
    public Result<PublishTaskVO> retryPublishTask(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        return Result.success(publishApplicationService.retryPublish(tenantId, id));
    }

    /**
     * 查询任务流转与回执审计日志
     */
    @GetMapping("/tasks/{id}/logs")
    public Result<List<PublishLogVO>> listTaskLogs(@PathVariable(name = "id") String id) {
        return Result.success(publishApplicationService.listTaskLogs(id));
    }

    /**
     * 餐饮行业错峰智能发布推荐时段
     */
    @GetMapping("/off-peak-recommendations")
    public Result<List<Map<String, String>>> getOffPeakRecommendations() {
        return Result.success(List.of(
            Map.of("slot", "11:15 - 11:45", "tag", "午餐高峰前抢占", "desc", "附近写字楼年轻白领浏览外卖与到店团购峰值", "heat", "98%"),
            Map.of("slot", "17:30 - 18:15", "tag", "下班晚高峰种草", "desc", "同城闺蜜聚会与情侣晚间聚餐决策黄金档", "heat", "99%"),
            Map.of("slot", "20:45 - 21:30", "tag", "深夜夜宵/周末引流", "desc", "夜宵烧烤老饕高频刷视频与周末打卡意向激发期", "heat", "94%")
        ));
    }
}
