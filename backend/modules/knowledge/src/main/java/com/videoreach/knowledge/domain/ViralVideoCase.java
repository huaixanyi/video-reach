package com.videoreach.knowledge.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.OffsetDateTime;

@TableName("viral_video_case")
public class ViralVideoCase {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String industryCode;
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
    private String tags;
    private OffsetDateTime createdAt;

    public ViralVideoCase() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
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
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
