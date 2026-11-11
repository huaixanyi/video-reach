package com.videoreach.content.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.content.application.ScriptApplicationService;
import com.videoreach.content.dto.*;
import jakarta.validation.Valid;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/content/scripts")
public class ScriptController {

    private final ScriptApplicationService scriptApplicationService;

    public ScriptController(ScriptApplicationService scriptApplicationService) {
        this.scriptApplicationService = scriptApplicationService;
    }

    private String resolveTenantId(String headerTenantId) {
        String ctxTenant = TenantContext.getTenantId();
        if (StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        return StringUtils.hasText(headerTenantId) ? headerTenantId : (StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default");
    }

    /**
     * AI 商业分镜脚本生成 (支持 A/B 版本对比、防价格幻觉、违规词护栏)
     */
    @PostMapping("/generate")
    public Result<List<ScriptVO>> generateScripts(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody GenerateScriptRequestDTO req) {
        List<ScriptVO> scripts = scriptApplicationService.generateScripts(resolveTenantId(tenantId), req);
        return Result.success(scripts);
    }

    /**
     * 获取分镜头脚本列表
     */
    @GetMapping
    public Result<List<ScriptVO>> listScripts(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "topicId", required = false) Long topicId,
            @RequestParam(name = "merchantId", required = false) Long merchantId,
            @RequestParam(name = "status", required = false, defaultValue = "ALL") String status) {
        List<ScriptVO> list = scriptApplicationService.listScripts(resolveTenantId(tenantId), topicId, merchantId, status);
        return Result.success(list);
    }

    /**
     * 获取分镜头脚本详情（含分镜数组）
     */
    @GetMapping("/{id}")
    public Result<ScriptVO> getScriptById(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") Long id) {
        ScriptVO script = scriptApplicationService.getScriptById(resolveTenantId(tenantId), id);
        return Result.success(script);
    }

    /**
     * 在线人工微调分镜头脚本（时长自动重算）
     */
    @PutMapping("/{id}")
    public Result<ScriptVO> updateScript(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") Long id,
            @RequestBody UpdateScriptDTO dto) {
        ScriptVO script = scriptApplicationService.updateScript(resolveTenantId(tenantId), id, dto);
        return Result.success(script);
    }

    /**
     * 锁定定稿分镜头脚本（接入下游混剪渲染）
     */
    @PutMapping("/{id}/finalize")
    public Result<ScriptVO> finalizeScript(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") Long id) {
        ScriptVO script = scriptApplicationService.finalizeScript(resolveTenantId(tenantId), id);
        return Result.success(script);
    }

    /**
     * 一键合规修复广告法极限词/违禁词
     */
    @PostMapping("/{id}/fix-violations")
    public Result<ScriptVO> autoFixViolations(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") Long id) {
        ScriptVO script = scriptApplicationService.autoFixViolatingWords(resolveTenantId(tenantId), id);
        return Result.success(script);
    }

    /**
     * 导出分镜头脚本（Markdown 表格或标准 JSON 格式）
     */
    @GetMapping("/{id}/export")
    public Result<ExportScriptVO> exportScript(
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable(name = "id") Long id,
            @RequestParam(name = "format", required = false, defaultValue = "MARKDOWN") String format) {
        ExportScriptVO exportVO = scriptApplicationService.exportScript(resolveTenantId(tenantId), id, format);
        return Result.success(exportVO);
    }
}
