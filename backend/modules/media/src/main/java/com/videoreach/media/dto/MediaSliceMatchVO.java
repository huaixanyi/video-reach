package com.videoreach.media.dto;

import java.io.Serializable;

public class MediaSliceMatchVO implements Serializable {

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
    private Double distance; // pgvector cosine distance
    private Integer matchScore; // 0-100% 相似度打分
    private String fileName;
    private String fileUrl;

    public MediaSliceMatchVO() {}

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

    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
}
