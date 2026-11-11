package com.videoreach.merchant.dto;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class ScriptPreviewVO {
    private String title;
    private String targetAudience;
    private String matchedStore;
    private String featuredProduct;
    private String matchedCampaign;
    private String hookScene;    // 第1段：0-3秒 痛点黄金钩子
    private String bodyScene;    // 第2段：4-15秒 卖点事实与真实到店价格
    private String ctaScene;     // 第3段：16-25秒 时效活动核销与转化引导
    private List<String> citedFacts = new ArrayList<>();
    private String trustLevel;
    private OffsetDateTime generatedAt;

    public ScriptPreviewVO() {
        this.trustLevel = "GRADE_A (Verified Zero Hallucination)";
        this.generatedAt = OffsetDateTime.now();
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }
    public String getMatchedStore() { return matchedStore; }
    public void setMatchedStore(String matchedStore) { this.matchedStore = matchedStore; }
    public String getFeaturedProduct() { return featuredProduct; }
    public void setFeaturedProduct(String featuredProduct) { this.featuredProduct = featuredProduct; }
    public String getMatchedCampaign() { return matchedCampaign; }
    public void setMatchedCampaign(String matchedCampaign) { this.matchedCampaign = matchedCampaign; }
    public String getHookScene() { return hookScene; }
    public void setHookScene(String hookScene) { this.hookScene = hookScene; }
    public String getBodyScene() { return bodyScene; }
    public void setBodyScene(String bodyScene) { this.bodyScene = bodyScene; }
    public String getCtaScene() { return ctaScene; }
    public void setCtaScene(String ctaScene) { this.ctaScene = ctaScene; }
    public List<String> getCitedFacts() { return citedFacts; }
    public void setCitedFacts(List<String> citedFacts) { this.citedFacts = citedFacts; }
    public String getTrustLevel() { return trustLevel; }
    public void setTrustLevel(String trustLevel) { this.trustLevel = trustLevel; }
    public OffsetDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(OffsetDateTime generatedAt) { this.generatedAt = generatedAt; }
}
