package com.videoreach.media.dto;

import java.io.Serializable;

public class MediaStatsVO implements Serializable {

    private long totalAssets;
    private long videoCount;
    private long imageCount;
    private long audioCount;
    private long totalSlicesCount;
    private String totalStorageSize;
    private long authorizedCount;

    public MediaStatsVO() {}

    public long getTotalAssets() { return totalAssets; }
    public void setTotalAssets(long totalAssets) { this.totalAssets = totalAssets; }

    public long getVideoCount() { return videoCount; }
    public void setVideoCount(long videoCount) { this.videoCount = videoCount; }

    public long getImageCount() { return imageCount; }
    public void setImageCount(long imageCount) { this.imageCount = imageCount; }

    public long getAudioCount() { return audioCount; }
    public void setAudioCount(long audioCount) { this.audioCount = audioCount; }

    public long getTotalSlicesCount() { return totalSlicesCount; }
    public void setTotalSlicesCount(long totalSlicesCount) { this.totalSlicesCount = totalSlicesCount; }

    public String getTotalStorageSize() { return totalStorageSize; }
    public void setTotalStorageSize(String totalStorageSize) { this.totalStorageSize = totalStorageSize; }

    public long getAuthorizedCount() { return authorizedCount; }
    public void setAuthorizedCount(long authorizedCount) { this.authorizedCount = authorizedCount; }
}
