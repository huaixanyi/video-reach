package com.videoreach.publishing.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;

public class CreatePublishTaskDTO implements Serializable {

    private Long merchantId = 1L;
    private Long storeId = 1L;
    private String projectId;
    private String reviewOrderId;

    @NotBlank(message = "发布视频标题不能为空")
    private String videoTitle;

    @NotBlank(message = "发布视频成片地址不能为空")
    private String videoUrl;

    private String coverUrl;
    private Double duration = 25.0;

    private String copywriting;
    private List<String> topicsTags;
    private String locationPoi;

    @NotBlank(message = "发布目标平台不能为空 (DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU, TIKTOK)")
    private String platform;

    private String publishAccountId;

    private String publishMode = "MANUAL_ASSIST"; // MANUAL_ASSIST, AUTO_API

    private OffsetDateTime scheduledAt;

    public CreatePublishTaskDTO() {}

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

    public List<String> getTopicsTags() { return topicsTags; }
    public void setTopicsTags(List<String> topicsTags) { this.topicsTags = topicsTags; }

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
}
