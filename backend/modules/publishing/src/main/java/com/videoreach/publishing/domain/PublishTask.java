package com.videoreach.publishing.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 视频发布排期与任务调度实体 (pub_publish_task)
 */
@TableName("pub_publish_task")
public class PublishTask {

    @TableId(type = IdType.INPUT)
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
    private String copywriting;
    private String topicsTags; // JSON array string
    private String locationPoi;
    private String platform; // DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU, TIKTOK
    private String publishAccountId;
    private String publishMode; // MANUAL_ASSIST, AUTO_API
    private OffsetDateTime scheduledAt;
    private String publishStatus; // SCHEDULED, PUBLISHING, PUBLISHED, PLATFORM_REVIEWING, FAILED
    private String platformPostId;
    private String platformPostUrl;
    private OffsetDateTime publishedAt;
    private String failReason;
    private Integer retryCount;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public PublishTask() {}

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

    public String getCopywriting() { return copywriting; }
    public void setCopywriting(String copywriting) { this.copywriting = copywriting; }

    public String getTopicsTags() { return topicsTags; }
    public void setTopicsTags(String topicsTags) { this.topicsTags = topicsTags; }

    public String getLocationPoi() { return locationPoi; }
    public void setLocationPoi(String locationPoi) { this.locationPoi = locationPoi; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getPublishAccountId() { return publishAccountId; }
    public void setPublishAccountId(String publishAccountId) { this.publishAccountId = publishAccountId; }

    public String getPublishMode() { return publishMode; }
    public void setPublishMode(String publishMode) { this.publishMode = publishMode; }

    public OffsetDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(OffsetDateTime scheduledAt) { this.scheduledAt = scheduledAt; }

    public String getPublishStatus() { return publishStatus; }
    public void setPublishStatus(String publishStatus) { this.publishStatus = publishStatus; }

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

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
