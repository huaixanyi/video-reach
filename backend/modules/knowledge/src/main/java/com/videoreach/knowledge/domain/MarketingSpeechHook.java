package com.videoreach.knowledge.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.OffsetDateTime;

@TableName("marketing_speech_hook")
public class MarketingSpeechHook {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String industryCode;
    private String sceneType;
    private String title;
    private String speechText;
    private Integer effectivenessScore;
    private OffsetDateTime createdAt;

    public MarketingSpeechHook() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIndustryCode() { return industryCode; }
    public void setIndustryCode(String industryCode) { this.industryCode = industryCode; }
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
