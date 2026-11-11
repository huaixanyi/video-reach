package com.videoreach.publishing.review.dto;

import java.io.Serializable;

public class ReviewStatsVO implements Serializable {

    private long totalOrders;
    private long pendingReviewCount;
    private long approvedCount;
    private long rejectedCount;
    private double factCheckPassRatePercent;
    private double avgReviewMinutes;

    public ReviewStatsVO() {}

    public long getTotalOrders() { return totalOrders; }
    public void setTotalOrders(long totalOrders) { this.totalOrders = totalOrders; }

    public long getPendingReviewCount() { return pendingReviewCount; }
    public void setPendingReviewCount(long pendingReviewCount) { this.pendingReviewCount = pendingReviewCount; }

    public long getApprovedCount() { return approvedCount; }
    public void setApprovedCount(long approvedCount) { this.approvedCount = approvedCount; }

    public long getRejectedCount() { return rejectedCount; }
    public void setRejectedCount(long rejectedCount) { this.rejectedCount = rejectedCount; }

    public double getFactCheckPassRatePercent() { return factCheckPassRatePercent; }
    public void setFactCheckPassRatePercent(double factCheckPassRatePercent) { this.factCheckPassRatePercent = factCheckPassRatePercent; }

    public double getAvgReviewMinutes() { return avgReviewMinutes; }
    public void setAvgReviewMinutes(double avgReviewMinutes) { this.avgReviewMinutes = avgReviewMinutes; }
}
