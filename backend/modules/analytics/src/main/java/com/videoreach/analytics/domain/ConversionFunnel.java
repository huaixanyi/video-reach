package com.videoreach.analytics.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 获客转化全链路漏斗模型实体 (an_conversion_funnel)
 */
@TableName("an_conversion_funnel")
public class ConversionFunnel {

    @TableId(type = IdType.INPUT)
    private String id;

    private String tenantId;
    private Long merchantId;
    private String stageCode;
    private String stageName;
    private Integer stageOrder;
    private Long userCount;
    private Double conversionRatePrev;
    private String description;
    private String statPeriod;
    private OffsetDateTime createdAt;

    public ConversionFunnel() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getStageCode() { return stageCode; }
    public void setStageCode(String stageCode) { this.stageCode = stageCode; }

    public String getStageName() { return stageName; }
    public void setStageName(String stageName) { this.stageName = stageName; }

    public Integer getStageOrder() { return stageOrder; }
    public void setStageOrder(Integer stageOrder) { this.stageOrder = stageOrder; }

    public Long getUserCount() { return userCount; }
    public void setUserCount(Long userCount) { this.userCount = userCount; }

    public Double getConversionRatePrev() { return conversionRatePrev; }
    public void setConversionRatePrev(Double conversionRatePrev) { this.conversionRatePrev = conversionRatePrev; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatPeriod() { return statPeriod; }
    public void setStatPeriod(String statPeriod) { this.statPeriod = statPeriod; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
