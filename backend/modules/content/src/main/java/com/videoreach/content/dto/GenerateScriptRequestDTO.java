package com.videoreach.content.dto;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

public class GenerateScriptRequestDTO implements Serializable {

    private Long topicId;

    @NotNull(message = "商家ID不能为空")
    private Long merchantId;

    private Long storeId;

    private String title;

    private String targetPlatform; // 抖音, 小红书, 微信视频号, 快手

    private Boolean generateAB = true; // 是否生成 A/B 双版本对比

    private String customRequirements; // 商家自定义补充提示词/诉求

    public GenerateScriptRequestDTO() {}

    public Long getTopicId() { return topicId; }
    public void setTopicId(Long topicId) { this.topicId = topicId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }

    public Boolean getGenerateAB() { return generateAB; }
    public void setGenerateAB(Boolean generateAB) { this.generateAB = generateAB; }

    public String getCustomRequirements() { return customRequirements; }
    public void setCustomRequirements(String customRequirements) { this.customRequirements = customRequirements; }
}
