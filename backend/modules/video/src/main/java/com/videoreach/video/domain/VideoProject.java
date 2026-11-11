package com.videoreach.video.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 视频生产工程主表实体 (vd_video_project)
 */
@TableName("vd_video_project")
public class VideoProject {

    @TableId(type = IdType.INPUT)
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
    private Double bgmVolume;
    private String ttsVoice;
    private Double ttsSpeed;
    private String watermarkText;
    private String subtitleStyle;
    private String status; // DRAFT, RENDERING, COMPLETED, FAILED
    private String videoUrl;
    private String coverUrl;
    private Double duration;
    private Long fileSize;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public VideoProject() {}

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

    public Double getBgmVolume() { return bgmVolume; }
    public void setBgmVolume(Double bgmVolume) { this.bgmVolume = bgmVolume; }

    public String getTtsVoice() { return ttsVoice; }
    public void setTtsVoice(String ttsVoice) { this.ttsVoice = ttsVoice; }

    public Double getTtsSpeed() { return ttsSpeed; }
    public void setTtsSpeed(Double ttsSpeed) { this.ttsSpeed = ttsSpeed; }

    public String getWatermarkText() { return watermarkText; }
    public void setWatermarkText(String watermarkText) { this.watermarkText = watermarkText; }

    public String getSubtitleStyle() { return subtitleStyle; }
    public void setSubtitleStyle(String subtitleStyle) { this.subtitleStyle = subtitleStyle; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
