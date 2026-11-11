package com.videoreach.analytics.controller;

import com.videoreach.analytics.application.AnalyticsApplicationService;
import com.videoreach.analytics.dto.AnalyticsOverviewVO;
import com.videoreach.analytics.dto.ConversionFunnelVO;
import com.videoreach.analytics.dto.StorePerformanceVO;
import com.videoreach.analytics.dto.VideoMetricVO;
import com.videoreach.common.core.result.Result;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final AnalyticsApplicationService analyticsApplicationService;

    public AnalyticsController(AnalyticsApplicationService analyticsApplicationService) {
        this.analyticsApplicationService = analyticsApplicationService;
    }

    /**
     * 获客全盘核心经济模型与传播总览
     */
    @GetMapping("/overview")
    public Result<AnalyticsOverviewVO> getOverview(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(analyticsApplicationService.getOverview(tenantId, merchantId));
    }

    /**
     * 获客全链路六阶段转化漏斗
     */
    @GetMapping("/funnel")
    public Result<List<ConversionFunnelVO>> getFunnel(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "period", required = false, defaultValue = "THIS_MONTH") String period) {
        return Result.success(analyticsApplicationService.getFunnel(tenantId, merchantId, period));
    }

    /**
     * 视频多平台传播指标明细与归因
     */
    @GetMapping("/videos")
    public Result<List<VideoMetricVO>> listVideos(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "platform", required = false) String platform,
            @RequestParam(name = "attributionTag", required = false) String attributionTag) {
        return Result.success(analyticsApplicationService.listVideoMetrics(tenantId, merchantId, platform, attributionTag));
    }

    /**
     * 跨门店获客效率排行榜
     */
    @GetMapping("/stores")
    public Result<List<StorePerformanceVO>> listStores(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        return Result.success(analyticsApplicationService.listStorePerformances(tenantId, merchantId));
    }

    /**
     * 触发多平台指标实时拉取同步
     */
    @PostMapping("/sync")
    public Result<Map<String, Object>> syncMetrics(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId) {
        int updated = analyticsApplicationService.syncMetrics(tenantId);
        return Result.success(Map.of(
            "status", "SYNC_COMPLETED",
            "updatedCount", updated,
            "message", "已拉取各矩阵社交平台最新播放量、完播率与到店线索指标！"
        ));
    }
}
