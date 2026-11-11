package com.videoreach.analytics.controller;

import com.videoreach.analytics.application.OptimizationApplicationService;
import com.videoreach.analytics.dto.*;
import com.videoreach.common.core.result.Result;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/optimization")
public class OptimizationController {

    private final OptimizationApplicationService optimizationService;

    public OptimizationController(OptimizationApplicationService optimizationService) {
        this.optimizationService = optimizationService;
    }

    /**
     * 10.0 获取 AI 运营优化大盘总览
     */
    @GetMapping("/overview")
    public Result<OptimizationOverviewVO> getOverview(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId) {
        return Result.success(optimizationService.getOverview(merchantId));
    }

    /**
     * 10.1 爆款视频结构特征列表
     */
    @GetMapping("/viral-patterns")
    public Result<List<ViralPatternVO>> getViralPatterns(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId) {
        return Result.success(optimizationService.getViralPatterns(merchantId));
    }

    /**
     * 10.1 爆款特征一键反哺至行业知识库
     */
    @PostMapping("/viral-patterns/{id}/sync-knowledge")
    public Result<ViralPatternVO> syncPatternToKnowledge(@PathVariable("id") Long id) {
        return Result.success(optimizationService.syncPatternToKnowledge(id));
    }

    /**
     * 10.2 低效视频留存诊断与流失点归因列表
     */
    @GetMapping("/diagnostics")
    public Result<List<DiagnosticReportVO>> getDiagnosticReports(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId,
            @RequestParam(name = "status", required = false, defaultValue = "ALL") String status) {
        return Result.success(optimizationService.getDiagnosticReports(merchantId, status));
    }

    /**
     * 10.2 采纳低效诊断优化改写建议
     */
    @PostMapping("/diagnostics/{id}/apply")
    public Result<DiagnosticReportVO> applyDiagnostic(@PathVariable("id") Long id) {
        return Result.success(optimizationService.applyDiagnostic(id));
    }

    /**
     * 10.3 下一周同城短视频内容策略 Agent 建议列表
     */
    @GetMapping("/strategies")
    public Result<List<StrategyRecommendationVO>> getStrategyRecommendations(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId,
            @RequestParam(name = "week", required = false) String week) {
        return Result.success(optimizationService.getStrategyRecommendations(merchantId, week));
    }

    /**
     * 10.3 一键采纳策略建议并推送至选题库
     */
    @PostMapping("/strategies/{id}/accept")
    public Result<StrategyRecommendationVO> acceptStrategy(@PathVariable("id") Long id) {
        return Result.success(optimizationService.acceptStrategy(id));
    }

    /**
     * 10.4 智能复盘周报/月报列表
     */
    @GetMapping("/reviews")
    public Result<List<ReviewReportVO>> getReviewReports(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId,
            @RequestParam(name = "reportType", required = false, defaultValue = "WEEKLY") String reportType) {
        return Result.success(optimizationService.getReviewReports(merchantId, reportType));
    }

    /**
     * 10.4 触发 AI 重新生成最新获客复盘报告
     */
    @PostMapping("/reviews/generate")
    public Result<ReviewReportVO> generateLatestReviewReport(
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId,
            @RequestParam(name = "reportType", required = false, defaultValue = "WEEKLY") String reportType) {
        return Result.success(optimizationService.generateLatestReviewReport(merchantId, reportType));
    }
}
