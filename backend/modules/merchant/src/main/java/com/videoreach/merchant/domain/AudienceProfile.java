package com.videoreach.merchant.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.OffsetDateTime;

/**
 * 目标受众客群画像实体 (为 AI 脚本注入受众痛点与转化诱因)
 */
@TableName("audience_profile")
public class AudienceProfile {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String tenantId;
    private Long merchantId;
    private Long brandId;
    private String name;
    private String demographics;
    private String painPoints;
    private String buyingMotivation;
    private String hesitations;
    private String suggestedCta;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public AudienceProfile() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Long getBrandId() {
        return brandId;
    }

    public void setBrandId(Long brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDemographics() {
        return demographics;
    }

    public void setDemographics(String demographics) {
        this.demographics = demographics;
    }

    public String getPainPoints() {
        return painPoints;
    }

    public void setPainPoints(String painPoints) {
        this.painPoints = painPoints;
    }

    public String getBuyingMotivation() {
        return buyingMotivation;
    }

    public void setBuyingMotivation(String buyingMotivation) {
        this.buyingMotivation = buyingMotivation;
    }

    public String getHesitations() {
        return hesitations;
    }

    public void setHesitations(String hesitations) {
        this.hesitations = hesitations;
    }

    public String getSuggestedCta() {
        return suggestedCta;
    }

    public void setSuggestedCta(String suggestedCta) {
        this.suggestedCta = suggestedCta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
