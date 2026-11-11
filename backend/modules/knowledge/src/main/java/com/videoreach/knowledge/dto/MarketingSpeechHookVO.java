package com.videoreach.knowledge.dto;

import java.time.OffsetDateTime;

public class MarketingSpeechHookVO {
    private Long id;
    private String industryCode;
    private String industryName;
    private String sceneType;
    private String title;
    private String speechText;
    private Integer effectivenessScore;
    private OffsetDateTime createdAt;

    public MarketingSpeechHookVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
    public String getIndustryName() { return industryName; }
    public void setIndustryName(String industryName) { this.industryName = industryName; }
    public String getSceneType() { return sceneType; }
    public void setSceneType(String sceneType) { this.sceneType = sceneType; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpeechText() { return speechText; }
    public void setSpeechText(String speechText) { this.speechText = speechText; }
    public Integer getEffectivenessScore() { return effectivenessScore; }
    public void setEffectivenessScore(Integer effectivenessScore) { this.effectivenessScore = effectivenessScore; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
