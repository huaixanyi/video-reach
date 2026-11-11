package com.videoreach.publishing.dto;

import java.io.Serializable;

public class PublishStatsVO implements Serializable {

    private Integer totalAccounts;
    private Integer activeAccounts;
    private Integer todayPublishedCount;
    private Integer scheduledCount;
    private Integer failedCount;
    private Double publishSuccessRatePercent;
    private Integer platformsCovered;

    public PublishStatsVO() {}

    public Integer getTotalAccounts() { return totalAccounts; }
    public void setTotalAccounts(Integer totalAccounts) { this.totalAccounts = totalAccounts; }

    public Integer getActiveAccounts() { return activeAccounts; }
    public void setActiveAccounts(Integer activeAccounts) { this.activeAccounts = activeAccounts; }

    public Integer getTodayPublishedCount() { return todayPublishedCount; }
    public void setTodayPublishedCount(Integer todayPublishedCount) { this.todayPublishedCount = todayPublishedCount; }

    public Integer getScheduledCount() { return scheduledCount; }
    public void setScheduledCount(Integer scheduledCount) { this.scheduledCount = scheduledCount; }

    public Integer getFailedCount() { return failedCount; }
    public void setFailedCount(Integer failedCount) { this.failedCount = failedCount; }

    public Double getPublishSuccessRatePercent() { return publishSuccessRatePercent; }
    public void setPublishSuccessRatePercent(Double publishSuccessRatePercent) { this.publishSuccessRatePercent = publishSuccessRatePercent; }

    public Integer getPlatformsCovered() { return platformsCovered; }
    public void setPlatformsCovered(Integer platformsCovered) { this.platformsCovered = platformsCovered; }
}
