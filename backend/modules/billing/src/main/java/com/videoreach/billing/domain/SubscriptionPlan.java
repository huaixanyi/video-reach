package com.videoreach.billing.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("bil_subscription_plan")
public class SubscriptionPlan {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("plan_code")
    private String planCode;

    @TableField("plan_name")
    private String planName;

    @TableField("monthly_price")
    private BigDecimal monthlyPrice;

    @TableField("annual_price")
    private BigDecimal annualPrice;

    @TableField("render_quota_monthly")
    private Integer renderQuotaMonthly;

    @TableField("compute_points_monthly")
    private Integer computePointsMonthly;

    @TableField("matrix_account_limit")
    private Integer matrixAccountLimit;

    @TableField("features")
    private String features;

    @TableField("is_recommended")
    private Boolean isRecommended;

    @TableField("status")
    private String status;

    @TableField("created_at")
    private LocalDateTime createdAt;

    public SubscriptionPlan() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public BigDecimal getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setMonthlyPrice(BigDecimal monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public BigDecimal getAnnualPrice() {
        return annualPrice;
    }

    public void setAnnualPrice(BigDecimal annualPrice) {
        this.annualPrice = annualPrice;
    }

    public Integer getRenderQuotaMonthly() {
        return renderQuotaMonthly;
    }

    public void setRenderQuotaMonthly(Integer renderQuotaMonthly) {
        this.renderQuotaMonthly = renderQuotaMonthly;
    }

    public Integer getComputePointsMonthly() {
        return computePointsMonthly;
    }

    public void setComputePointsMonthly(Integer computePointsMonthly) {
        this.computePointsMonthly = computePointsMonthly;
    }

    public Integer getMatrixAccountLimit() {
        return matrixAccountLimit;
    }

    public void setMatrixAccountLimit(Integer matrixAccountLimit) {
        this.matrixAccountLimit = matrixAccountLimit;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }

    public Boolean getIsRecommended() {
        return isRecommended;
    }

    public void setIsRecommended(Boolean isRecommended) {
        this.isRecommended = isRecommended;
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
}
