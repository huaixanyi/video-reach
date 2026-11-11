package com.videoreach.media.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 视频场景抽帧切片表实体 (md_media_slice)
 */
@TableName("md_media_slice")
public class MediaSlice implements Serializable {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String mediaId;
    private Integer sliceIndex;
    private Double startTime;
    private Double endTime;
    private Double duration;
    private String keyframeUrl;
    private String sceneLabel;
    private String shotType;
    private String description;
    @TableField(exist = false)
    private String embedding; // vector(768)
    private OffsetDateTime createdAt;

    public MediaSlice() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMediaId() { return mediaId; }
    public void setMediaId(String mediaId) { this.mediaId = mediaId; }

    public Integer getSliceIndex() { return sliceIndex; }
    public void setSliceIndex(Integer sliceIndex) { this.sliceIndex = sliceIndex; }

    public Double getStartTime() { return startTime; }
    public void setStartTime(Double startTime) { this.startTime = startTime; }

    public Double getEndTime() { return endTime; }
    public void setEndTime(Double endTime) { this.endTime = endTime; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getKeyframeUrl() { return keyframeUrl; }
    public void setKeyframeUrl(String keyframeUrl) { this.keyframeUrl = keyframeUrl; }

    public String getSceneLabel() { return sceneLabel; }
    public void setSceneLabel(String sceneLabel) { this.sceneLabel = sceneLabel; }

    public String getShotType() { return shotType; }
    public void setShotType(String shotType) { this.shotType = shotType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEmbedding() { return embedding; }
    public void setEmbedding(String embedding) { this.embedding = embedding; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
