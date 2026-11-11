package com.videoreach.analytics.dto;

import java.io.Serializable;

public class ConversionFunnelVO implements Serializable {

    private String id;
    private String stageCode;
    private String stageName;
    private Integer stageOrder;
    private Long userCount;
    private String formattedUserCount;
    private Double conversionRatePrev;
    private Double dropoffRate;
    private String description;

    public ConversionFunnelVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStageCode() { return stageCode; }
    public void setStageCode(String stageCode) { this.stageCode = stageCode; }

    public String getStageName() { return stageName; }
    public void setStageName(String stageName) { this.stageName = stageName; }

    public Integer getStageOrder() { return stageOrder; }
    public void setStageOrder(Integer stageOrder) { this.stageOrder = stageOrder; }

    public Long getUserCount() { return userCount; }
    public void setUserCount(Long userCount) { this.userCount = userCount; }

    public String getFormattedUserCount() { return formattedUserCount; }
    public void setFormattedUserCount(String formattedUserCount) { this.formattedUserCount = formattedUserCount; }

    public Double getConversionRatePrev() { return conversionRatePrev; }
    public void setConversionRatePrev(Double conversionRatePrev) { this.conversionRatePrev = conversionRatePrev; }

    public Double getDropoffRate() { return dropoffRate; }
    public void setDropoffRate(Double dropoffRate) { this.dropoffRate = dropoffRate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
