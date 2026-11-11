package com.videoreach.media.dto;

import java.io.Serializable;

public class MediaSliceVO implements Serializable {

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

    public MediaSliceVO() {}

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
}
