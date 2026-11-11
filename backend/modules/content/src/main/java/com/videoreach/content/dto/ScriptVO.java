package com.videoreach.content.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class ScriptVO implements Serializable {

    private Long id;
    private String tenantId;
    private Long topicId;
    private String topicTitle;
    private Long merchantId;
    private String merchantName;
    private Long storeId;
    private String storeName;
    private String storeAddress;
    private String title;
    private Integer duration;
    private String version;
    private String versionName;
    private String targetPlatform;
    private String hookText;
    private String bodyText;
    private String ctaText;
    private String bgmSuggestion;
    private String aspectRatio;
    private String status;
    private Boolean factChecked;
    private String violatingWords;
    private List<String> violatingWordsList = new ArrayList<>();
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<ScriptSceneVO> scenes = new ArrayList<>();

    public ScriptVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getTopicId() { return topicId; }
    public void setTopicId(Long topicId) { this.topicId = topicId; }

    public String getTopicTitle() { return topicTitle; }
    public void setTopicTitle(String topicTitle) { this.topicTitle = topicTitle; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public String getStoreAddress() { return storeAddress; }
    public void setStoreAddress(String storeAddress) { this.storeAddress = storeAddress; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getVersionName() { return versionName; }
    public void setVersionName(String versionName) { this.versionName = versionName; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }

    public String getHookText() { return hookText; }
    public void setHookText(String hookText) { this.hookText = hookText; }

    public String getBodyText() { return bodyText; }
    public void setBodyText(String bodyText) { this.bodyText = bodyText; }

    public String getCtaText() { return ctaText; }
    public void setCtaText(String ctaText) { this.ctaText = ctaText; }

    public String getBgmSuggestion() { return bgmSuggestion; }
    public void setBgmSuggestion(String bgmSuggestion) { this.bgmSuggestion = bgmSuggestion; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getFactChecked() { return factChecked; }
    public void setFactChecked(Boolean factChecked) { this.factChecked = factChecked; }

    public String getViolatingWords() { return violatingWords; }
    public void setViolatingWords(String violatingWords) { this.violatingWords = violatingWords; }

    public List<String> getViolatingWordsList() { return violatingWordsList; }
    public void setViolatingWordsList(List<String> violatingWordsList) { this.violatingWordsList = violatingWordsList; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<ScriptSceneVO> getScenes() { return scenes; }
    public void setScenes(List<ScriptSceneVO> scenes) { this.scenes = scenes; }
}
