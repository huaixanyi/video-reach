package com.videoreach.billing.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDate;
import java.time.LocalDateTime;

@TableName("bil_tenant_subscription")
public class TenantSubscription {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("tenant_id")
    private String tenantId;

    @TableField("merchant_id")
    private Long merchantId;

    @TableField("plan_code")
    private String planCode;

    @TableField("plan_name")
    private String planName;

    @TableField("billing_cycle")
    private String billingCycle;

    @TableField("start_date")
    private LocalDate startDate;

    @TableField("expire_date")
    private LocalDate expireDate;

    @TableField("remaining_compute_points")
    private Integer remainingComputePoints;

    @TableField("total_compute_points")
    private Integer totalComputePoints;

    @TableField("monthly_rendered_count")
    private Integer monthlyRenderedCount;

    @TableField("monthly_render_quota")
    private Integer monthlyRenderQuota;

    @TableField("auto_renew")
    private Boolean autoRenew;

    @TableField("status")
    private String status;

    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;

    public TenantSubscription() {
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
