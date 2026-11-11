package com.videoreach.knowledge.dto;

import java.time.OffsetDateTime;
import java.util.List;

public class ViralVideoCaseVO {
    private Long id;
    private String industryCode;
    private String industryName;
    private String caseCode;
    private String title;
    private String platform;
    private String videoType;
    private String viewsCount;
    private String conversionRate;
    private String hookScript;
    private String bodyScript;
    private String ctaScript;
    private String keyTakeaways;
    private List<String> tags;
    private OffsetDateTime createdAt;

    public ViralVideoCaseVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public String getIndustryName() { return industryName; }
    public void setIndustryName(String industryName) { this.industryName = industryName; }
    public String getCaseCode() { return caseCode; }
    public void setCaseCode(String caseCode) { this.caseCode = caseCode; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
    public String getVideoType() { return videoType; }
    public void setVideoType(String videoType) { this.videoType = videoType; }
    public String getViewsCount() { return viewsCount; }
    public void setViewsCount(String viewsCount) { this.viewsCount = viewsCount; }
    public String getConversionRate() { return conversionRate; }
    public void setConversionRate(String conversionRate) { this.conversionRate = conversionRate; }
    public String getHookScript() { return hookScript; }
    public void setHookScript(String hookScript) { this.hookScript = hookScript; }
    public String getBodyScript() { return bodyScript; }
    public void setBodyScript(String bodyScript) { this.bodyScript = bodyScript; }
    public String getCtaScript() { return ctaScript; }
    public void setCtaScript(String ctaScript) { this.ctaScript = ctaScript; }
    public String getKeyTakeaways() { return keyTakeaways; }
    public void setKeyTakeaways(String keyTakeaways) { this.keyTakeaways = keyTakeaways; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
