package com.videoreach.publishing.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;

public class PublishTaskVO implements Serializable {

    private String id;
    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String projectId;
    private String reviewOrderId;
    private String videoTitle;
    private String videoUrl;
    private String coverUrl;
    private Double duration;
    private String formattedDuration;
    private String copywriting;
    private List<String> topicsTags;
    private String locationPoi;
    private String platform;
    private String platformLabel;
    private String publishAccountId;
    private String publishAccountName;
    private String publishAccountAvatar;
    private String publishMode;
    private String publishModeLabel;
    private OffsetDateTime scheduledAt;
    private String publishStatus;
    private String publishStatusLabel;
    private String platformPostId;
    private String platformPostUrl;
    private OffsetDateTime publishedAt;
    private String failReason;
    private Integer retryCount;
    private OffsetDateTime createdAt;

    public PublishTaskVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getReviewOrderId() { return reviewOrderId; }
    public void setReviewOrderId(String reviewOrderId) { this.reviewOrderId = reviewOrderId; }

    public String getVideoTitle() { return videoTitle; }
    public void setVideoTitle(String videoTitle) { this.videoTitle = videoTitle; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getFormattedDuration() { return formattedDuration; }
    public void setFormattedDuration(String formattedDuration) { this.formattedDuration = formattedDuration; }

    public String getCopywriting() { return copywriting; }
    public void setCopywriting(String copywriting) { this.copywriting = copywriting; }

    public List<String> getTopicsTags() { return topicsTags; }
    public void setTopicsTags(List<String> topicsTags) { this.topicsTags = topicsTags; }

    public String getLocationPoi() { return locationPoi; }
    public void setLocationPoi(String locationPoi) { this.locationPoi = locationPoi; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getPlatformLabel() { return platformLabel; }
    public void setPlatformLabel(String platformLabel) { this.platformLabel = platformLabel; }

    public String getPublishAccountId() { return publishAccountId; }
    public void setPublishAccountId(String publishAccountId) { this.publishAccountId = publishAccountId; }

    public String getPublishAccountName() { return publishAccountName; }
    public void setPublishAccountName(String publishAccountName) { this.publishAccountName = publishAccountName; }

    public String getPublishAccountAvatar() { return publishAccountAvatar; }
    public void setPublishAccountAvatar(String publishAccountAvatar) { this.publishAccountAvatar = publishAccountAvatar; }

    public String getPublishMode() { return publishMode; }
    public void setPublishMode(String publishMode) { this.publishMode = publishMode; }

    public String getPublishModeLabel() { return publishModeLabel; }
    public void setPublishModeLabel(String publishModeLabel) { this.publishModeLabel = publishModeLabel; }

    public OffsetDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(OffsetDateTime scheduledAt) { this.scheduledAt = scheduledAt; }

    public String getPublishStatus() { return publishStatus; }
    public void setPublishStatus(String publishStatus) { this.publishStatus = publishStatus; }

    public String getPublishStatusLabel() { return publishStatusLabel; }
    public void setPublishStatusLabel(String publishStatusLabel) { this.publishStatusLabel = publishStatusLabel; }

    public String getPlatformPostId() { return platformPostId; }
    public void setPlatformPostId(String platformPostId) { this.platformPostId = platformPostId; }

    public String getPlatformPostUrl() { return platformPostUrl; }
    public void setPlatformPostUrl(String platformPostUrl) { this.platformPostUrl = platformPostUrl; }

    public OffsetDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(OffsetDateTime publishedAt) { this.publishedAt = publishedAt; }

    public String getFailReason() { return failReason; }
    public void setFailReason(String failReason) { this.failReason = failReason; }

    public Integer getRetryCount() { return retryCount; }
    public void setRetryCount(Integer retryCount) { this.retryCount = retryCount; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
