package com.videoreach.analytics.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 爆款特征展示VO
 */
public class ViralPatternVO {
    private Long id;
    private Long merchantId;
    private String sourceVideoTitle;
    private String platform;
    private String hookType;
    private String hookTypeName;
    private String hookTitle;
    private String hookScript;
    private BigDecimal retentionGoldenRate;
    private BigDecimal completionRate;
    private BigDecimal cpl;
    private String highFreqKeywords;
    private String bgmStyle;
    private String ctaPattern;
    private Boolean syncedToKnowledge;
    private Long knowledgeRefId;
    private LocalDateTime createdAt;

    public ViralPatternVO() {}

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

    public String getSourceVideoTitle() {
        return sourceVideoTitle;
    }

    public void setSourceVideoTitle(String sourceVideoTitle) {
        this.sourceVideoTitle = sourceVideoTitle;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getHookType() {
        return hookType;
    }

    public void setHookType(String hookType) {
        this.hookType = hookType;
    }

    public String getHookTypeName() {
        return hookTypeName;
    }

    public void setHookTypeName(String hookTypeName) {
        this.hookTypeName = hookTypeName;
    }

    public String getHookTitle() {
        return hookTitle;
    }

    public void setHookTitle(String hookTitle) {
        this.hookTitle = hookTitle;
    }

    public String getHookScript() {
        return hookScript;
    }

    public void setHookScript(String hookScript) {
        this.hookScript = hookScript;
    }

    public BigDecimal getRetentionGoldenRate() {
        return retentionGoldenRate;
    }

    public void setRetentionGoldenRate(BigDecimal retentionGoldenRate) {
        this.retentionGoldenRate = retentionGoldenRate;
    }

    public BigDecimal getCompletionRate() {
        return completionRate;
    }

    public void setCompletionRate(BigDecimal completionRate) {
        this.completionRate = completionRate;
    }

    public BigDecimal getCpl() {
        return cpl;
    }

    public void setCpl(BigDecimal cpl) {
        this.cpl = cpl;
    }

    public String getHighFreqKeywords() {
        return highFreqKeywords;
    }

    public void setHighFreqKeywords(String highFreqKeywords) {
        this.highFreqKeywords = highFreqKeywords;
    }

    public String getBgmStyle() {
        return bgmStyle;
    }

    public void setBgmStyle(String bgmStyle) {
        this.bgmStyle = bgmStyle;
    }

    public String getCtaPattern() {
        return ctaPattern;
    }

    public void setCtaPattern(String ctaPattern) {
        this.ctaPattern = ctaPattern;
    }

    public Boolean getSyncedToKnowledge() {
        return syncedToKnowledge;
    }

    public void setSyncedToKnowledge(Boolean syncedToKnowledge) {
        this.syncedToKnowledge = syncedToKnowledge;
    }

    public Long getKnowledgeRefId() {
        return knowledgeRefId;
    }

    public void setKnowledgeRefId(Long knowledgeRefId) {
        this.knowledgeRefId = knowledgeRefId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
