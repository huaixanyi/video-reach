package com.videoreach.knowledge.dto;

public class RAGSearchRequestDTO {
    private String query;
    private String industryCode;
    private Long merchantId;
    private Integer topK = 5;
    private Double minSimilarity = 0.5;

    public RAGSearchRequestDTO() {}

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public Integer getTopK() { return topK != null ? topK : 5; }
    public void setTopK(Integer topK) { this.topK = topK; }
    public Double getMinSimilarity() { return minSimilarity != null ? minSimilarity : 0.5; }
    public void setMinSimilarity(Double minSimilarity) { this.minSimilarity = minSimilarity; }
}
