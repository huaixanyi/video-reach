package com.videoreach.media.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.media.application.MediaApplicationService;
import com.videoreach.media.dto.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/media")
public class MediaController {

    private final MediaApplicationService mediaApplicationService;

    public MediaController(MediaApplicationService mediaApplicationService) {
        this.mediaApplicationService = mediaApplicationService;
    }

    private String resolveTenant(String headerTenantId) {
        String ctxTenant = com.videoreach.common.web.context.TenantContext.getTenantId();
        if (org.springframework.util.StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        if (org.springframework.util.StringUtils.hasText(headerTenantId) && !"tenant_default".equals(headerTenantId)) {
            return headerTenantId;
        }
        return org.springframework.util.StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default";
    }

    /**
     * 获取素材资产库列表
     */
    @GetMapping("/assets")
    public Result<List<MediaAssetVO>> listAssets(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "fileType", required = false, defaultValue = "ALL") String fileType,
            @RequestParam(name = "category", required = false, defaultValue = "ALL") String category,
            @RequestParam(name = "copyrightStatus", required = false, defaultValue = "ALL") String copyrightStatus,
            @RequestParam(name = "keyword", required = false) String keyword) {
        List<MediaAssetVO> list = mediaApplicationService.listMediaAssets(
                resolveTenant(tenantId), merchantId, fileType, category, copyrightStatus, keyword);
        return Result.success(list);
    }

    /**
     * 获取单个素材详情 (含分镜切片)
     */
    @GetMapping("/assets/{id}")
    public Result<MediaAssetVO> getAssetById(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        MediaAssetVO asset = mediaApplicationService.getMediaAssetById(resolveTenant(tenantId), id);
        return Result.success(asset);
    }

    /**
     * 获取素材资产库统计分析
     */
    @GetMapping("/stats")
    public Result<MediaStatsVO> getStats(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false) Long merchantId) {
        MediaStatsVO stats = mediaApplicationService.getMediaStats(resolveTenant(tenantId), merchantId);
        return Result.success(stats);
    }

    /**
     * 上传素材至 MinIO 对象存储中心
     */
    @PostMapping("/assets/upload")
    public Result<MediaAssetVO> uploadAsset(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "merchantId", required = false, defaultValue = "1") Long merchantId,
            @RequestParam(name = "storeId", required = false, defaultValue = "1") Long storeId,
            @RequestParam(name = "file") MultipartFile file,
            @RequestParam(name = "category", required = false, defaultValue = "招牌产品特写") String category,
            @RequestParam(name = "tags", required = false) List<String> tags) {
        MediaAssetVO vo = mediaApplicationService.uploadMediaAsset(
                resolveTenant(tenantId), merchantId, storeId, file, category, tags);
        return Result.success(vo);
    }

    /**
     * 智能镜头素材推荐匹配引擎 (根据脚本分镜 Visual 语义召回最匹配的切片)
     */
    @PostMapping("/assets/match")
    public Result<MediaMatchResultVO> matchMedia(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestBody MatchMediaRequestDTO req) {
        MediaMatchResultVO result = mediaApplicationService.matchMediaForScriptScene(resolveTenant(tenantId), req);
        return Result.success(result);
    }

    /**
     * 触发视频 AI 场景切片与关键帧抽帧分析 (FFmpeg Scene Detection)
     */
    @PostMapping("/assets/{id}/slice")
    public Result<MediaAssetVO> extractSlices(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        MediaAssetVO vo = mediaApplicationService.extractSceneSlices(resolveTenant(tenantId), id);
        return Result.success(vo);
    }

    /**
     * 更新素材资产分类、标签及版权信息
     */
    @PutMapping("/assets/{id}")
    public Result<MediaAssetVO> updateAsset(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id,
            @RequestBody UpdateMediaAssetDTO dto) {
        MediaAssetVO vo = mediaApplicationService.updateMediaAsset(resolveTenant(tenantId), id, dto);
        return Result.success(vo);
    }

    /**
     * 删除素材资产
     */
    @DeleteMapping("/assets/{id}")
    public Result<Boolean> deleteAsset(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") String id) {
        mediaApplicationService.deleteMediaAsset(resolveTenant(tenantId), id);
        return Result.success(true);
    }
}
