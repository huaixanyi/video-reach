package com.videoreach.publishing.review.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class SubmitReviewDTO implements Serializable {

    @NotBlank(message = "视频工程ID不能为空")
    private String projectId;

    private Long merchantId;
    private Long storeId;
    private String title;
    private String videoUrl;
    private String coverUrl;
    private Double duration;
    private String voiceoverText;

    public SubmitReviewDTO() {}

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getVoiceoverText() { return voiceoverText; }
    public void setVoiceoverText(String voiceoverText) { this.voiceoverText = voiceoverText; }
}
