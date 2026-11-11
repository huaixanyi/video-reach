package com.videoreach.publishing.review.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.publishing.review.application.ReviewApplicationService;
import com.videoreach.publishing.review.dto.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/review")
public class ReviewController {

    private final ReviewApplicationService reviewApplicationService;

    public ReviewController(ReviewApplicationService reviewApplicationService) {
        this.reviewApplicationService = reviewApplicationService;
    }

    /**
     * 审核中枢核心 KPI 统计
     */
    @GetMapping("/stats")
    public Result<ReviewStatsVO> getStats(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(reviewApplicationService.getReviewStats(tenantId, merchantId));
    }

    /**
     * 审核工单列表检索过滤
     */
    @GetMapping("/orders")
    public Result<List<ReviewOrderVO>> listOrders(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "keyword", required = false) String keyword) {
        return Result.success(reviewApplicationService.listReviewOrders(tenantId, merchantId, status, keyword));
    }

    /**
     * 获取单个审核工单详情
     */
    @GetMapping("/orders/{id}")
    public Result<ReviewOrderVO> getOrderById(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        return Result.success(reviewApplicationService.getReviewOrderById(tenantId, id));
    }

    /**
     * 提交视频成片进入三层审核流水线 (执行事实核验 + 合规极限词拦截)
     */
    @PostMapping("/orders")
    public Result<ReviewOrderVO> submitToReview(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody SubmitReviewDTO dto) {
        return Result.success(reviewApplicationService.submitToReview(tenantId, dto));
    }

    /**
     * 执行人工终审裁决 (放行通过 APPROVED、打回驳回 REJECTED、退回重新剪辑 RE_EDIT)
     */
    @PostMapping("/orders/{id}/decision")
    public Result<ReviewOrderVO> processDecision(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id,
            @Valid @RequestBody ReviewActionDTO dto) {
        return Result.success(reviewApplicationService.processReviewDecision(tenantId, id, dto));
    }

    /**
     * 查询工单审核流转审计日志
     */
    @GetMapping("/orders/{id}/logs")
    public Result<List<AuditLogVO>> listAuditLogs(@PathVariable(name = "id") String id) {
        return Result.success(reviewApplicationService.listAuditLogs(id));
    }

    /**
     * 获取平台合规与广告法规则词库
     */
    @GetMapping("/rules")
    public Result<List<ComplianceRuleVO>> listRules() {
        return Result.success(reviewApplicationService.listComplianceRules());
    }
}
