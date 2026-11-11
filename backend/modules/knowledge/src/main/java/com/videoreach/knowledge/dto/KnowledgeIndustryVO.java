package com.videoreach.knowledge.dto;

import java.time.OffsetDateTime;
import java.util.List;

public class KnowledgeIndustryVO {
    private Long id;
    private String industryCode;
    private String industryName;
    private String iconName;
    private String marketingLogic;
    private List<String> recommendedHooks;
    private List<String> trustElements;
    private Boolean isActive;
    private OffsetDateTime createdAt;

    public KnowledgeIndustryVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public String getIndustryName() { return industryName; }
    public void setIndustryName(String industryName) { this.industryName = industryName; }
    public String getIconName() { return iconName; }
    public void setIconName(String iconName) { this.iconName = iconName; }
    public String getMarketingLogic() { return marketingLogic; }
    public void setMarketingLogic(String marketingLogic) { this.marketingLogic = marketingLogic; }
    public List<String> getRecommendedHooks() { return recommendedHooks; }
    public void setRecommendedHooks(List<String> recommendedHooks) { this.recommendedHooks = recommendedHooks; }
    public List<String> getTrustElements() { return trustElements; }
    public void setTrustElements(List<String> trustElements) { this.trustElements = trustElements; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
