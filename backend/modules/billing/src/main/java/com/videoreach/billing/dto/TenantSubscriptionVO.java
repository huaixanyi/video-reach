package com.videoreach.billing.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TenantSubscriptionVO {

    private Long id;
    private String tenantId;
    private Long merchantId;
    private String planCode;
    private String planName;
    private String billingCycle;
    private LocalDate startDate;
    private LocalDate expireDate;
    private Integer remainingComputePoints;
    private Integer totalComputePoints;
    private Integer monthlyRenderedCount;
    private Integer monthlyRenderQuota;
    private Boolean autoRenew;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TenantSubscriptionVO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    public Integer getRemainingComputePoints() {
        return remainingComputePoints;
    }

    public void setRemainingComputePoints(Integer remainingComputePoints) {
        this.remainingComputePoints = remainingComputePoints;
    }

    public Integer getTotalComputePoints() {
        return totalComputePoints;
    }

    public void setTotalComputePoints(Integer totalComputePoints) {
        this.totalComputePoints = totalComputePoints;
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

    public Boolean getAutoRenew() {
        return autoRenew;
    }

    public void setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
