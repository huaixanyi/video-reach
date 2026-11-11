package com.videoreach.knowledge.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.knowledge.dto.*;
import com.videoreach.knowledge.service.KnowledgeBaseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 行业知识库与 RAG 检索 Controller
 */
@RestController
@RequestMapping("/api/v1/knowledge")
public class KnowledgeController {

    private final KnowledgeBaseService knowledgeService;

    public KnowledgeController(KnowledgeBaseService knowledgeService) {
        this.knowledgeService = knowledgeService;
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

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        return Result.success(Map.of(
                "module", "knowledge",
                "status", "UP",
                "pgvectorSupported", true
        ));
    }

    /**
     * 1. 行业分类与核心营销逻辑列表
     */
    @GetMapping("/industries")
    public Result<List<KnowledgeIndustryVO>> listIndustries() {
        return Result.success(knowledgeService.listIndustries());
    }

    /**
     * 2. 知识库文档列表 (支持行业与商家私域筛选)
     */
    @GetMapping("/documents")
    public Result<List<KnowledgeDocumentVO>> listDocuments(
            @RequestParam(value = "industryCode", required = false) String industryCode,
            @RequestParam(value = "merchantId", required = false) Long merchantId,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(knowledgeService.listDocuments(resolveTenant(tenantId), industryCode, merchantId));
    }

    /**
     * 3. 上传/创建知识库文档 (自动文本分块并生成 768 维向量)
     */
    @PostMapping("/documents")
    public Result<KnowledgeDocumentVO> createDocument(
            @Valid @RequestBody CreateKnowledgeDocumentDTO dto,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(knowledgeService.createDocument(resolveTenant(tenantId), dto));
    }

    /**
     * 4. 查询指定文档的切片列表
     */
    @GetMapping("/documents/{id}/chunks")
    public Result<List<KnowledgeChunkVO>> listChunks(
            @PathVariable("id") Long docId,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(knowledgeService.listChunksByDocId(resolveTenant(tenantId), docId));
    }

    /**
     * 5. 行业短视频爆款案例库
     */
    @GetMapping("/viral-cases")
    public Result<List<ViralVideoCaseVO>> listViralCases(
            @RequestParam(value = "industryCode", required = false) String industryCode,
            @RequestParam(value = "platform", required = false) String platform) {
        return Result.success(knowledgeService.listViralCases(industryCode, platform));
    }

    /**
     * 6. 行业高转化营销金句话术库
     */
    @GetMapping("/speech-hooks")
    public Result<List<MarketingSpeechHookVO>> listSpeechHooks(
            @RequestParam(value = "industryCode", required = false) String industryCode,
            @RequestParam(value = "sceneType", required = false) String sceneType) {
        return Result.success(knowledgeService.listSpeechHooks(industryCode, sceneType));
    }

    /**
     * 7. 混合语义 RAG 检索实验室 (pgvector 余弦相似度召回 + 关键词重排)
     */
    @PostMapping("/search")
    public Result<RAGSearchResultVO> searchRAG(
            @RequestBody RAGSearchRequestDTO req,
            @RequestHeader(value = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(knowledgeService.searchRAG(resolveTenant(tenantId), req));
    }
}
