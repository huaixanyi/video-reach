package com.videoreach.billing.dto;

import java.math.BigDecimal;

public class AdminBillingOverviewVO {

    private TenantSubscriptionVO subscription;
    private Integer totalComputePoints;
    private Integer remainingComputePoints;
    private Integer monthlyRenderedCount;
    private Integer monthlyRenderQuota;
    private BigDecimal totalSpentAmount;
    private BigDecimal totalCostSaved;
    private BigDecimal averageProfitMargin;
    private Integer activeMiddlewareCount;
    private Integer totalMiddlewareCount;

    public AdminBillingOverviewVO() {
    }

    public TenantSubscriptionVO getSubscription() {
        return subscription;
    }

    public void setSubscription(TenantSubscriptionVO subscription) {
        this.subscription = subscription;
    }

    public Integer getTotalComputePoints() {
        return totalComputePoints;
    }

    public void setTotalComputePoints(Integer totalComputePoints) {
        this.totalComputePoints = totalComputePoints;
    }

    public Integer getRemainingComputePoints() {
        return remainingComputePoints;
    }

    public void setRemainingComputePoints(Integer remainingComputePoints) {
        this.remainingComputePoints = remainingComputePoints;
    }

    public Integer getMonthlyRenderedCount() {
        return monthlyRenderedCount;
    }

    public void setMonthlyRenderedCount(Integer monthlyRenderedCount) {
        this.monthlyRenderedCount = monthlyRenderedCount;
    }

    public Integer getMonthlyRenderQuota() {
        return monthlyRenderQuota;
    }

    public void setMonthlyRenderQuota(Integer monthlyRenderQuota) {
        this.monthlyRenderQuota = monthlyRenderQuota;
    }

    public BigDecimal getTotalSpentAmount() {
        return totalSpentAmount;
    }

    public void setTotalSpentAmount(BigDecimal totalSpentAmount) {
        this.totalSpentAmount = totalSpentAmount;
    }

    public BigDecimal getTotalCostSaved() {
        return totalCostSaved;
    }

    public void setTotalCostSaved(BigDecimal totalCostSaved) {
        this.totalCostSaved = totalCostSaved;
    }

    public BigDecimal getAverageProfitMargin() {
        return averageProfitMargin;
    }

    public void setAverageProfitMargin(BigDecimal averageProfitMargin) {
        this.averageProfitMargin = averageProfitMargin;
    }

    public Integer getActiveMiddlewareCount() {
        return activeMiddlewareCount;
    }

    public void setActiveMiddlewareCount(Integer activeMiddlewareCount) {
        this.activeMiddlewareCount = activeMiddlewareCount;
    }

    public Integer getTotalMiddlewareCount() {
        return totalMiddlewareCount;
    }

    public void setTotalMiddlewareCount(Integer totalMiddlewareCount) {
        this.totalMiddlewareCount = totalMiddlewareCount;
    }
}
