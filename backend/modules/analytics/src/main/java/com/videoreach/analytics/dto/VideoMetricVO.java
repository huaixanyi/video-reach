package com.videoreach.analytics.dto;

import java.io.Serializable;
import java.util.List;

public class VideoMetricVO implements Serializable {

    private String id;
    private String platform;
    private String platformLabel;
    private String videoTitle;
    private String coverUrl;
    private Long viewsCount;
    private String formattedViewsCount;
    private Long likesCount;
    private Long commentsCount;
    private Long favoritesCount;
    private Long sharesCount;
    private Double fiveSecRate;
    private Double completionRate;
    private Double engagementRate;
    private List<Integer> retentionCurve;
    private Integer leadsCount;
    private String attributionTag;
    private String attributionTagLabel;
    private String attributionReason;

    public VideoMetricVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getPlatformLabel() { return platformLabel; }
    public void setPlatformLabel(String platformLabel) { this.platformLabel = platformLabel; }

    public String getVideoTitle() { return videoTitle; }
    public void setVideoTitle(String videoTitle) { this.videoTitle = videoTitle; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Long getViewsCount() { return viewsCount; }
    public void setViewsCount(Long viewsCount) { this.viewsCount = viewsCount; }

    public String getFormattedViewsCount() { return formattedViewsCount; }
    public void setFormattedViewsCount(String formattedViewsCount) { this.formattedViewsCount = formattedViewsCount; }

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

    public List<Integer> getRetentionCurve() { return retentionCurve; }
    public void setRetentionCurve(List<Integer> retentionCurve) { this.retentionCurve = retentionCurve; }

    public Integer getLeadsCount() { return leadsCount; }
    public void setLeadsCount(Integer leadsCount) { this.leadsCount = leadsCount; }

    public String getAttributionTag() { return attributionTag; }
    public void setAttributionTag(String attributionTag) { this.attributionTag = attributionTag; }

    public String getAttributionTagLabel() { return attributionTagLabel; }
    public void setAttributionTagLabel(String attributionTagLabel) { this.attributionTagLabel = attributionTagLabel; }

    public String getAttributionReason() { return attributionReason; }
    public void setAttributionReason(String attributionReason) { this.attributionReason = attributionReason; }
}
