package com.videoreach.analytics.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 视频多平台传播指标实体 (an_video_metric)
 */
@TableName("an_video_metric")
public class VideoMetric {

    @TableId(type = IdType.INPUT)
    private String id;

    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String publishTaskId;
    private String projectId;
    private String videoTitle;
    private String platform;
    private String coverUrl;
    private Long viewsCount;
    private Long likesCount;
    private Long commentsCount;
    private Long favoritesCount;
    private Long sharesCount;
    private Double fiveSecRate;
    private Double completionRate;
    private Double engagementRate;
    private String retentionCurve; // JSON array string e.g. [100, 88, 72, ...]
    private Integer leadsCount;
    private String attributionTag; // HIGH_CONVERSION, AVERAGE, LOW_RETENTION
    private String attributionReason;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public VideoMetric() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getPublishTaskId() { return publishTaskId; }
    public void setPublishTaskId(String publishTaskId) { this.publishTaskId = publishTaskId; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getVideoTitle() { return videoTitle; }
    public void setVideoTitle(String videoTitle) { this.videoTitle = videoTitle; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Long getViewsCount() { return viewsCount; }
    public void setViewsCount(Long viewsCount) { this.viewsCount = viewsCount; }

    public Long getLikesCount() { return likesCount; }
    public void setLikesCount(Long likesCount) { this.likesCount = likesCount; }

    public Long getCommentsCount() { return commentsCount; }
    public void setCommentsCount(Long commentsCount) { this.commentsCount = commentsCount; }

    public Long getFavoritesCount() { return favoritesCount; }
    public void setFavoritesCount(Long favoritesCount) { this.favoritesCount = favoritesCount; }

    public Long getSharesCount() { return sharesCount; }
    public void setSharesCount(Long sharesCount) { this.sharesCount = sharesCount; }

    public Double getFiveSecRate() { return fiveSecRate; }
    public void setFiveSecRate(Double fiveSecRate) { this.fiveSecRate = fiveSecRate; }

    public Double getCompletionRate() { return completionRate; }
    public void setCompletionRate(Double completionRate) { this.completionRate = completionRate; }

    public Double getEngagementRate() { return engagementRate; }
    public void setEngagementRate(Double engagementRate) { this.engagementRate = engagementRate; }

    public String getRetentionCurve() { return retentionCurve; }
    public void setRetentionCurve(String retentionCurve) { this.retentionCurve = retentionCurve; }

    public Integer getLeadsCount() { return leadsCount; }
    public void setLeadsCount(Integer leadsCount) { this.leadsCount = leadsCount; }

    public String getAttributionTag() { return attributionTag; }
    public void setAttributionTag(String attributionTag) { this.attributionTag = attributionTag; }

    public String getAttributionReason() { return attributionReason; }
    public void setAttributionReason(String attributionReason) { this.attributionReason = attributionReason; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
