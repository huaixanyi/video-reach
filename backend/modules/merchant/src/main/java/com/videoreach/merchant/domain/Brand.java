package com.videoreach.merchant.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.videoreach.common.core.entity.BaseEntity;

/**
 * 品牌视觉规范与声音实体
 */
@TableName("brand")
public class Brand extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("tenant_id")
    private String tenantId;

    @TableField("merchant_id")
    private Long merchantId;

    @TableField("brand_code")
    private String brandCode;

    @TableField("name")
    private String name;

    @TableField("slogan")
    private String slogan;

    @TableField("positioning")
    private String positioning;

    @TableField("brand_story")
    private String brandStory;

    @TableField("tone_voice")
    private String toneVoice;

    @TableField("primary_color")
    private String primaryColor;

    @TableField("secondary_color")
    private String secondaryColor;

    @TableField("logo_light_url")
    private String logoLightUrl;

    @TableField("logo_dark_url")
    private String logoDarkUrl;

    @TableField("watermark_rule")
    private String watermarkRule;

    @TableField("recommended_words")
    private String recommendedWords;

    @TableField("forbidden_words")
    private String forbiddenWords;

    @TableField("status")
    private String status;

    @TableLogic
    @TableField("is_deleted")
    private Integer isDeleted;

    public Brand() {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String getTenantId() {
        return tenantId;
    }

    @Override
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getBrandCode() {
        return brandCode;
    }

    public void setBrandCode(String brandCode) {
        this.brandCode = brandCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlogan() {
        return slogan;
    }

    public void setSlogan(String slogan) {
        this.slogan = slogan;
    }

    public String getPositioning() {
        return positioning;
    }

    public void setPositioning(String positioning) {
        this.positioning = positioning;
    }

    public String getBrandStory() {
        return brandStory;
    }

    public void setBrandStory(String brandStory) {
        this.brandStory = brandStory;
    }

    public String getToneVoice() {
        return toneVoice;
    }

    public void setToneVoice(String toneVoice) {
        this.toneVoice = toneVoice;
    }

    public String getPrimaryColor() {
        return primaryColor;
    }

    public void setPrimaryColor(String primaryColor) {
        this.primaryColor = primaryColor;
    }

    public String getSecondaryColor() {
        return secondaryColor;
    }

    public void setSecondaryColor(String secondaryColor) {
        this.secondaryColor = secondaryColor;
    }

    public String getLogoLightUrl() {
        return logoLightUrl;
    }

    public void setLogoLightUrl(String logoLightUrl) {
        this.logoLightUrl = logoLightUrl;
    }

    public String getLogoDarkUrl() {
        return logoDarkUrl;
    }

    public void setLogoDarkUrl(String logoDarkUrl) {
        this.logoDarkUrl = logoDarkUrl;
    }

    public String getWatermarkRule() {
        return watermarkRule;
    }

    public void setWatermarkRule(String watermarkRule) {
        this.watermarkRule = watermarkRule;
    }

    public String getRecommendedWords() {
        return recommendedWords;
    }

    public void setRecommendedWords(String recommendedWords) {
        this.recommendedWords = recommendedWords;
    }

    public String getForbiddenWords() {
        return forbiddenWords;
    }

    public void setForbiddenWords(String forbiddenWords) {
        this.forbiddenWords = forbiddenWords;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public Integer getIsDeleted() {
        return isDeleted;
    }

    @Override
    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }
}
