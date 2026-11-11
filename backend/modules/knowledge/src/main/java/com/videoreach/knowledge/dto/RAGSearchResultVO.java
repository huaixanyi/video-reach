package com.videoreach.knowledge.dto;

import java.util.ArrayList;
import java.util.List;

public class RAGSearchResultVO {
    private String query;
    private String industryCode;
    private int matchCount;
    private List<KnowledgeChunkVO> matchedChunks = new ArrayList<>();
    private String synthesizedPromptContext; // 拼装好的 RAG 上下文段落，供下游 LLM 直接使用

    public RAGSearchResultVO() {}

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public int getMatchCount() { return matchCount; }
    public void setMatchCount(int matchCount) { this.matchCount = matchCount; }
    public List<KnowledgeChunkVO> getMatchedChunks() { return matchedChunks; }
    public void setMatchedChunks(List<KnowledgeChunkVO> matchedChunks) { this.matchedChunks = matchedChunks; }
    public String getSynthesizedPromptContext() { return synthesizedPromptContext; }
    public void setSynthesizedPromptContext(String synthesizedPromptContext) { this.synthesizedPromptContext = synthesizedPromptContext; }
}
