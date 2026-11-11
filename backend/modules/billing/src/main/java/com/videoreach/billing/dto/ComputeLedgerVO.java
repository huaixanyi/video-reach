package com.videoreach.billing.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ComputeLedgerVO {

    private Long id;
    private Long merchantId;
    private String taskType;
    private String description;
    private String resourceUsage;
    private Integer pointsDeducted;
    private BigDecimal estimatedCost;
    private BigDecimal merchantProfitMargin;
    private LocalDateTime createdAt;

    public ComputeLedgerVO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResourceUsage() {
        return resourceUsage;
    }

    public void setResourceUsage(String resourceUsage) {
        this.resourceUsage = resourceUsage;
    }

    public Integer getPointsDeducted() {
        return pointsDeducted;
    }

    public void setPointsDeducted(Integer pointsDeducted) {
        this.pointsDeducted = pointsDeducted;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public BigDecimal getMerchantProfitMargin() {
        return merchantProfitMargin;
    }

    public void setMerchantProfitMargin(BigDecimal merchantProfitMargin) {
        this.merchantProfitMargin = merchantProfitMargin;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
