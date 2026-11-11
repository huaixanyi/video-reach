package com.videoreach.merchant.dto;

import java.util.List;

public class CreateAudienceProfileDTO {
    private Long merchantId;
    private Long brandId;
    private String name;
    private String demographics;
    private List<String> painPoints;
    private List<String> buyingMotivation;
    private List<String> hesitations;
    private String suggestedCta;

    public CreateAudienceProfileDTO() {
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
}
