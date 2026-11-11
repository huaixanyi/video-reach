package com.videoreach.content.dto;

import java.time.OffsetDateTime;

public class TopicVO {
    private Long id;
    private String tenantId;
    private Long merchantId;
    private String merchantName;
    private Long storeId;
    private String storeName;
    private String title;
    private String industry;
    private String targetAudience;
    private String hook;
    private Integer score;
    private String status;
    private String topicType;
    private String categoryTag;
    private String marketingGoal;
    private String targetPlatform;
    private Long associatedProductId;
    private String associatedProductName;
    private Long associatedCampaignId;
    private String associatedCampaignName;
    private OffsetDateTime scheduledPublishTime;
    private Long scriptId;
    private Boolean isDuplicateRisk;
    private Double similarityWithExisting;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public TopicVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }

    public String getHook() { return hook; }
    public void setHook(String hook) { this.hook = hook; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTopicType() { return topicType; }
    public void setTopicType(String topicType) { this.topicType = topicType; }

    public String getCategoryTag() { return categoryTag; }
    public void setCategoryTag(String categoryTag) { this.categoryTag = categoryTag; }

    public String getMarketingGoal() { return marketingGoal; }
    public void setMarketingGoal(String marketingGoal) { this.marketingGoal = marketingGoal; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }

    public Long getAssociatedProductId() { return associatedProductId; }
    public void setAssociatedProductId(Long associatedProductId) { this.associatedProductId = associatedProductId; }

    public String getAssociatedProductName() { return associatedProductName; }
    public void setAssociatedProductName(String associatedProductName) { this.associatedProductName = associatedProductName; }

    public Long getAssociatedCampaignId() { return associatedCampaignId; }
    public void setAssociatedCampaignId(Long associatedCampaignId) { this.associatedCampaignId = associatedCampaignId; }

    public String getAssociatedCampaignName() { return associatedCampaignName; }
    public void setAssociatedCampaignName(String associatedCampaignName) { this.associatedCampaignName = associatedCampaignName; }

    public OffsetDateTime getScheduledPublishTime() { return scheduledPublishTime; }
    public void setScheduledPublishTime(OffsetDateTime scheduledPublishTime) { this.scheduledPublishTime = scheduledPublishTime; }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public Boolean getIsDuplicateRisk() { return isDuplicateRisk; }
    public void setIsDuplicateRisk(Boolean duplicateRisk) { isDuplicateRisk = duplicateRisk; }

    public Double getSimilarityWithExisting() { return similarityWithExisting; }
    public void setSimilarityWithExisting(Double similarityWithExisting) { this.similarityWithExisting = similarityWithExisting; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
