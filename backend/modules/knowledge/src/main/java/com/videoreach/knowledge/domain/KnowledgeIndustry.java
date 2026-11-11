package com.videoreach.knowledge.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.OffsetDateTime;

@TableName("knowledge_industry")
public class KnowledgeIndustry {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String industryCode;
    private String industryName;
    private String iconName;
    private String marketingLogic;
    private String recommendedHooks;
    private String trustElements;
    private Boolean isActive;
    private OffsetDateTime createdAt;

    public KnowledgeIndustry() {}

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
    public String getRecommendedHooks() { return recommendedHooks; }
    public void setRecommendedHooks(String recommendedHooks) { this.recommendedHooks = recommendedHooks; }
    public String getTrustElements() { return trustElements; }
    public void setTrustElements(String trustElements) { this.trustElements = trustElements; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
