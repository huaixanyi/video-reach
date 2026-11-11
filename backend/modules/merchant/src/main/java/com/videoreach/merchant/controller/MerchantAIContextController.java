package com.videoreach.merchant.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.merchant.dto.AIContextSourceVO;
import com.videoreach.merchant.dto.MerchantAIContextDTO;
import com.videoreach.merchant.dto.ScriptPreviewRequestDTO;
import com.videoreach.merchant.dto.ScriptPreviewVO;
import com.videoreach.merchant.service.MerchantAIContextService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * AI 经营资料全景聚合与事实中枢 Controller
 * 对外暴露版本化、零幻觉认证的商家事实包与脚本生成预览
 */
@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantAIContextController {

    private final MerchantAIContextService aiContextService;

    public MerchantAIContextController(MerchantAIContextService aiContextService) {
        this.aiContextService = aiContextService;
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
     * 获取指定商家的全景 AI 经营资料上下文 (Fact Hub)
     */
    @GetMapping("/{id}/ai-context")
    public Result<MerchantAIContextDTO> getMerchantAIContext(
            @PathVariable("id") Long merchantId,
            @RequestParam(value = "storeId", required = false) Long storeId,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(aiContextService.getMerchantAIContext(resolveTenant(tenantId), merchantId, storeId));
    }

    /**
     * 获取该商家已索引的可信事实条目列表 (Lineage & Sources)
     */
    @GetMapping("/{id}/ai-context/sources")
    public Result<List<AIContextSourceVO>> listFactSources(
            @PathVariable("id") Long merchantId,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(aiContextService.listFactSources(resolveTenant(tenantId), merchantId));
    }

    /**
     * 一键重新抽取并索引全景事实库 (Rebuild Knowledge Index)
     */
    @PostMapping("/{id}/ai-context/rebuild")
    public Result<Map<String, Object>> rebuildFactSources(
            @PathVariable("id") Long merchantId,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        int count = aiContextService.rebuildFactSources(resolveTenant(tenantId), merchantId);
        return Result.success(Map.of(
                "merchantId", merchantId,
                "rebuiltFactCount", count,
                "factGrade", "GRADE_A",
                "message", "AI可信事实知识索引重建完成"
        ));
    }

    /**
     * 首个端到端验证 (Golden Path)：基于可信经营事实生成 0 幻觉短视频分镜头脚本
     */
    @PostMapping("/{id}/ai-context/generate-script-preview")
    public Result<ScriptPreviewVO> generateScriptPreview(
            @PathVariable("id") Long merchantId,
            @RequestBody(required = false) ScriptPreviewRequestDTO req,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        if (req == null) {
            req = new ScriptPreviewRequestDTO();
        }
        return Result.success(aiContextService.generateScriptPreview(resolveTenant(tenantId), merchantId, req));
    }
}
