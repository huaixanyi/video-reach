package com.videoreach.analytics.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 策略推荐VO
 */
public class StrategyRecommendationVO {
    private Long id;
    private Long merchantId;
    private String recommendWeek;
    private String platform;
    private String strategyType;
    private String strategyTypeName;
    private String topicTitle;
    private String recommendedHook;
    private String shootingGuide;
    private String targetAudience;
    private BigDecimal expectedCpl;
    private String expectedViews;
    private Boolean accepted;
    private Long associatedTopicId;
    private LocalDateTime createdAt;

    public StrategyRecommendationVO() {}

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

    public String getRecommendWeek() {
        return recommendWeek;
    }

    public void setRecommendWeek(String recommendWeek) {
        this.recommendWeek = recommendWeek;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getStrategyType() {
        return strategyType;
    }

    public void setStrategyType(String strategyType) {
        this.strategyType = strategyType;
    }

    public String getStrategyTypeName() {
        return strategyTypeName;
    }

    public void setStrategyTypeName(String strategyTypeName) {
        this.strategyTypeName = strategyTypeName;
    }

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public String getRecommendedHook() {
        return recommendedHook;
    }

    public void setRecommendedHook(String recommendedHook) {
        this.recommendedHook = recommendedHook;
    }

    public String getShootingGuide() {
        return shootingGuide;
    }

    public void setShootingGuide(String shootingGuide) {
        this.shootingGuide = shootingGuide;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public BigDecimal getExpectedCpl() {
        return expectedCpl;
    }

    public void setExpectedCpl(BigDecimal expectedCpl) {
        this.expectedCpl = expectedCpl;
    }

    public String getExpectedViews() {
        return expectedViews;
    }

    public void setExpectedViews(String expectedViews) {
        this.expectedViews = expectedViews;
    }

    public Boolean getAccepted() {
        return accepted;
    }

    public void setAccepted(Boolean accepted) {
        this.accepted = accepted;
    }

    public Long getAssociatedTopicId() {
        return associatedTopicId;
    }

    public void setAssociatedTopicId(Long associatedTopicId) {
        this.associatedTopicId = associatedTopicId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
