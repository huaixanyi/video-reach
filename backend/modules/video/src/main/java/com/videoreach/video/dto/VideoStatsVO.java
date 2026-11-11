package com.videoreach.video.dto;

import java.io.Serializable;

public class VideoStatsVO implements Serializable {

    private long totalProjects;
    private long completedProjects;
    private long renderingProjects;
    private double avgRenderDurationSeconds;
    private double successRatePercent;
    private String totalStorageSize;

    public VideoStatsVO() {}

    public long getTotalProjects() { return totalProjects; }
    public void setTotalProjects(long totalProjects) { this.totalProjects = totalProjects; }

    public long getCompletedProjects() { return completedProjects; }
    public void setCompletedProjects(long completedProjects) { this.completedProjects = completedProjects; }

    public long getRenderingProjects() { return renderingProjects; }
    public void setRenderingProjects(long renderingProjects) { this.renderingProjects = renderingProjects; }

    public double getAvgRenderDurationSeconds() { return avgRenderDurationSeconds; }
    public void setAvgRenderDurationSeconds(double avgRenderDurationSeconds) { this.avgRenderDurationSeconds = avgRenderDurationSeconds; }

    public double getSuccessRatePercent() { return successRatePercent; }
    public void setSuccessRatePercent(double successRatePercent) { this.successRatePercent = successRatePercent; }

    public String getTotalStorageSize() { return totalStorageSize; }
    public void setTotalStorageSize(String totalStorageSize) { this.totalStorageSize = totalStorageSize; }
}
