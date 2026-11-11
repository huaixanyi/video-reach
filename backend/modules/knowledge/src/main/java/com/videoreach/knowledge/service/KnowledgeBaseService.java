package com.videoreach.knowledge.service;

import com.videoreach.knowledge.dto.*;
import java.util.List;

public interface KnowledgeBaseService {

    List<KnowledgeIndustryVO> listIndustries();

    List<KnowledgeDocumentVO> listDocuments(String tenantId, String industryCode, Long merchantId);

    KnowledgeDocumentVO createDocument(String tenantId, CreateKnowledgeDocumentDTO dto);

    List<KnowledgeChunkVO> listChunksByDocId(String tenantId, Long docId);

    List<ViralVideoCaseVO> listViralCases(String industryCode, String platform);

    List<MarketingSpeechHookVO> listSpeechHooks(String industryCode, String sceneType);

    RAGSearchResultVO searchRAG(String tenantId, RAGSearchRequestDTO req);
}
