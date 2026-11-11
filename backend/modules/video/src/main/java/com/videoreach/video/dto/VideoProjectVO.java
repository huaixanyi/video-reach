package com.videoreach.video.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class VideoProjectVO implements Serializable {

    private String id;
    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String title;
    private Long scriptId;
    private Long topicId;
    private String aspectRatio;
    private String resolution;
    private Double fps;
    private String bgmTrack;
    private String bgmTrackName;
    private Double bgmVolume;
    private String ttsVoice;
    private String ttsVoiceName;
    private Double ttsSpeed;
    private String watermarkText;
    private String subtitleStyle;
    private String status;
    private String statusLabel;
    private String videoUrl;
    private String coverUrl;
    private Double duration;
    private String formattedDuration;
    private Long fileSize;
    private String formattedSize;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public VideoProjectVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public Long getTopicId() { return topicId; }
    public void setTopicId(Long topicId) { this.topicId = topicId; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public Double getFps() { return fps; }
    public void setFps(Double fps) { this.fps = fps; }

    public String getBgmTrack() { return bgmTrack; }
    public void setBgmTrack(String bgmTrack) { this.bgmTrack = bgmTrack; }

    public String getBgmTrackName() { return bgmTrackName; }
    public void setBgmTrackName(String bgmTrackName) { this.bgmTrackName = bgmTrackName; }

    public Double getBgmVolume() { return bgmVolume; }
    public void setBgmVolume(Double bgmVolume) { this.bgmVolume = bgmVolume; }

    public String getTtsVoice() { return ttsVoice; }
    public void setTtsVoice(String ttsVoice) { this.ttsVoice = ttsVoice; }

    public String getTtsVoiceName() { return ttsVoiceName; }
    public void setTtsVoiceName(String ttsVoiceName) { this.ttsVoiceName = ttsVoiceName; }

    public Double getTtsSpeed() { return ttsSpeed; }
    public void setTtsSpeed(Double ttsSpeed) { this.ttsSpeed = ttsSpeed; }

    public String getWatermarkText() { return watermarkText; }
    public void setWatermarkText(String watermarkText) { this.watermarkText = watermarkText; }

    public String getSubtitleStyle() { return subtitleStyle; }
    public void setSubtitleStyle(String subtitleStyle) { this.subtitleStyle = subtitleStyle; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getStatusLabel() { return statusLabel; }
    public void setStatusLabel(String statusLabel) { this.statusLabel = statusLabel; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getFormattedDuration() { return formattedDuration; }
    public void setFormattedDuration(String formattedDuration) { this.formattedDuration = formattedDuration; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getFormattedSize() { return formattedSize; }
    public void setFormattedSize(String formattedSize) { this.formattedSize = formattedSize; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
