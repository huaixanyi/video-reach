package com.videoreach.knowledge.provider;

import com.videoreach.knowledge.dto.RAGSearchResultVO;

/**
 * 跨模块知识检索服务契约接口
 * 供 AI 选题模块 (03. topic) 与 AI 脚本模块 (04. script) 直接跨模块安全检索行业知识
 */
public interface KnowledgeRetrievalProvider {

    /**
     * 执行行业知识 RAG 检索
     *
     * @param tenantId     租户隔离键
     * @param query        检索查询词/主题
     * @param industryCode 目标行业代码 (如 FOOD_BEVERAGE, BEAUTY_SALON)
     * @param topK         召回最大切片数
     * @return 召回切片与预拼装提示词段落
     */
    RAGSearchResultVO retrieveKnowledge(String tenantId, String query, String industryCode, int topK);
}
