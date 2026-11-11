package com.videoreach.billing.dto;

import java.math.BigDecimal;
import java.util.List;

public class SubscriptionPlanVO {

    private Long id;
    private String planCode;
    private String planName;
    private BigDecimal monthlyPrice;
    private BigDecimal annualPrice;
    private Integer renderQuotaMonthly;
    private Integer computePointsMonthly;
    private Integer matrixAccountLimit;
    private List<String> features;
    private Boolean isRecommended;
    private String status;

    public SubscriptionPlanVO() {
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

    public List<String> getFeatures() {
        return features;
    }

    public void setFeatures(List<String> features) {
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
}
