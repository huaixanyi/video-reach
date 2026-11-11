package com.videoreach.merchant.dto;

public class ScriptPreviewRequestDTO {
    private Long storeId;
    private Long productId;
    private Long audienceId;
    private Long campaignId;
    private String angle; // 探店体验 / 周末特惠 / 招牌推荐 / 启蒙体验

    public ScriptPreviewRequestDTO() {}

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Long getAudienceId() { return audienceId; }
    public void setAudienceId(Long audienceId) { this.audienceId = audienceId; }
    public Long getCampaignId() { return campaignId; }
    public void setCampaignId(Long campaignId) { this.campaignId = campaignId; }
    public String getAngle() { return angle; }
    public void setAngle(String angle) { this.angle = angle; }
}
