package com.videoreach.content.domain.topic;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 选题实体 (对应 ct_topic 表)
 */
@TableName("ct_topic")
public class Topic {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String tenantId;
    private Long merchantId;
    private Long storeId;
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
    private Long associatedCampaignId;
    private OffsetDateTime scheduledPublishTime;
    private Long scriptId;

    @TableField(exist = false)
    private String embedding;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public Topic() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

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

    public Long getAssociatedCampaignId() { return associatedCampaignId; }
    public void setAssociatedCampaignId(Long associatedCampaignId) { this.associatedCampaignId = associatedCampaignId; }

    public OffsetDateTime getScheduledPublishTime() { return scheduledPublishTime; }
    public void setScheduledPublishTime(OffsetDateTime scheduledPublishTime) { this.scheduledPublishTime = scheduledPublishTime; }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public String getEmbedding() { return embedding; }
    public void setEmbedding(String embedding) { this.embedding = embedding; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
