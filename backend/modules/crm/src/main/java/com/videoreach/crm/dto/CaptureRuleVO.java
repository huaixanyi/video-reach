package com.videoreach.crm.dto;

import java.time.LocalDateTime;

/**
 * 捕获规则展示VO
 */
public class CaptureRuleVO {
    private Long id;
    private Long merchantId;
    private String ruleName;
    private String channel;
    private String keywords;
    private String intentLevel;
    private String intentLevelName;
    private String autoTag;
    private Boolean enabled;
    private LocalDateTime createdAt;

    public CaptureRuleVO() {}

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

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getIntentLevel() {
        return intentLevel;
    }

    public void setIntentLevel(String intentLevel) {
        this.intentLevel = intentLevel;
    }

    public String getIntentLevelName() {
        return intentLevelName;
    }

    public void setIntentLevelName(String intentLevelName) {
        this.intentLevelName = intentLevelName;
    }

    public String getAutoTag() {
        return autoTag;
    }

    public void setAutoTag(String autoTag) {
        this.autoTag = autoTag;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
