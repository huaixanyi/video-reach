package com.videoreach.content.dto;

import jakarta.validation.constraints.NotNull;

public class GenerateTopicRequestDTO {

    @NotNull(message = "商家主体ID不能为空")
    private Long merchantId;

    private Long storeId;
    private String industryCode;
    private String topicType;
    private String targetAudience;
    private Long associatedProductId;
    private Long associatedCampaignId;
    private String inspirationPrompt;
    private Integer count = 3;

    public GenerateTopicRequestDTO() {}

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }

    public String getTopicType() { return topicType; }
    public void setTopicType(String topicType) { this.topicType = topicType; }

    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }

    public Long getAssociatedProductId() { return associatedProductId; }
    public void setAssociatedProductId(Long associatedProductId) { this.associatedProductId = associatedProductId; }

    public Long getAssociatedCampaignId() { return associatedCampaignId; }
    public void setAssociatedCampaignId(Long associatedCampaignId) { this.associatedCampaignId = associatedCampaignId; }

    public String getInspirationPrompt() { return inspirationPrompt; }
    public void setInspirationPrompt(String inspirationPrompt) { this.inspirationPrompt = inspirationPrompt; }

    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
}
