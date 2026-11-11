package com.videoreach.merchant.dto;

import java.time.OffsetDateTime;
import java.util.List;

public class AudienceProfileVO {
    private Long id;
    private String tenantId;
    private Long merchantId;
    private Long brandId;
    private String brandName;
    private String name;
    private String demographics;
    private List<String> painPoints;
    private List<String> buyingMotivation;
    private List<String> hesitations;
    private String suggestedCta;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public AudienceProfileVO() {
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

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDemographics() {
        return demographics;
    }

    public void setDemographics(String demographics) {
        this.demographics = demographics;
    }

    public List<String> getPainPoints() {
        return painPoints;
    }

    public void setPainPoints(List<String> painPoints) {
        this.painPoints = painPoints;
    }

    public List<String> getBuyingMotivation() {
        return buyingMotivation;
    }

    public void setBuyingMotivation(List<String> buyingMotivation) {
        this.buyingMotivation = buyingMotivation;
    }

    public List<String> getHesitations() {
        return hesitations;
    }

    public void setHesitations(List<String> hesitations) {
        this.hesitations = hesitations;
    }

    public String getSuggestedCta() {
        return suggestedCta;
    }

    public void setSuggestedCta(String suggestedCta) {
        this.suggestedCta = suggestedCta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
