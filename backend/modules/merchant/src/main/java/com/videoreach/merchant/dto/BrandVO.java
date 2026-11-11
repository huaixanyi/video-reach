package com.videoreach.merchant.dto;

import java.time.OffsetDateTime;
import java.util.List;

public class BrandVO {

    private Long id;
    private String tenantId;
    private Long merchantId;
    private String brandCode;
    private String name;
    private String slogan;
    private String positioning;
    private String brandStory;
    private String toneVoice;
    private String primaryColor;
    private String secondaryColor;
    private String logoLightUrl;
    private String logoDarkUrl;
    private String watermarkRule;
    private List<String> recommendedWords;
    private List<String> forbiddenWords;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public BrandVO() {}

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

    public String getBrandCode() {
        return brandCode;
    }

    public void setBrandCode(String brandCode) {
        this.brandCode = brandCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlogan() {
        return slogan;
    }

    public void setSlogan(String slogan) {
        this.slogan = slogan;
    }

    public String getPositioning() {
        return positioning;
    }

    public void setPositioning(String positioning) {
        this.positioning = positioning;
    }

    public String getBrandStory() {
        return brandStory;
    }

    public void setBrandStory(String brandStory) {
        this.brandStory = brandStory;
    }

    public String getToneVoice() {
        return toneVoice;
    }

    public void setToneVoice(String toneVoice) {
        this.toneVoice = toneVoice;
    }

    public String getPrimaryColor() {
        return primaryColor;
    }

    public void setPrimaryColor(String primaryColor) {
        this.primaryColor = primaryColor;
    }

    public String getSecondaryColor() {
        return secondaryColor;
    }

    public void setSecondaryColor(String secondaryColor) {
        this.secondaryColor = secondaryColor;
    }

    public String getLogoLightUrl() {
        return logoLightUrl;
    }

    public void setLogoLightUrl(String logoLightUrl) {
        this.logoLightUrl = logoLightUrl;
    }

    public String getLogoDarkUrl() {
        return logoDarkUrl;
    }

    public void setLogoDarkUrl(String logoDarkUrl) {
        this.logoDarkUrl = logoDarkUrl;
    }

    public String getWatermarkRule() {
        return watermarkRule;
    }

    public void setWatermarkRule(String watermarkRule) {
        this.watermarkRule = watermarkRule;
    }

    public List<String> getRecommendedWords() {
        return recommendedWords;
    }

    public void setRecommendedWords(List<String> recommendedWords) {
        this.recommendedWords = recommendedWords;
    }

    public List<String> getForbiddenWords() {
        return forbiddenWords;
    }

    public void setForbiddenWords(List<String> forbiddenWords) {
        this.forbiddenWords = forbiddenWords;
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
