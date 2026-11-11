package com.videoreach.merchant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CreateBrandDTO {

    @NotNull(message = "商家主体ID不能为空")
    private Long merchantId;

    @NotBlank(message = "品牌名称不能为空")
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

    public CreateBrandDTO() {}

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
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
}
