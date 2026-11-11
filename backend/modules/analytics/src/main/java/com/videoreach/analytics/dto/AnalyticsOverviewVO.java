package com.videoreach.analytics.dto;

import java.io.Serializable;

public class AnalyticsOverviewVO implements Serializable {

    private Long totalViews;
    private String formattedTotalViews;
    private Integer totalLeads;
    private Integer totalStoreVisits;
    private Double avgCompletionRate;
    private Double avgCpl;
    private String formattedAvgCpl;
    private Double totalGmv;
    private String formattedTotalGmv;
    private Double overallRoi;
    private Double monthlyGrowthRatePercent;
    private String topPlatform;
    private Double topPlatformSharePercent;

    public AnalyticsOverviewVO() {}

    public Long getTotalViews() { return totalViews; }
    public void setTotalViews(Long totalViews) { this.totalViews = totalViews; }

    public String getFormattedTotalViews() { return formattedTotalViews; }
    public void setFormattedTotalViews(String formattedTotalViews) { this.formattedTotalViews = formattedTotalViews; }

    public Integer getTotalLeads() { return totalLeads; }
    public void setTotalLeads(Integer totalLeads) { this.totalLeads = totalLeads; }

    public Integer getTotalStoreVisits() { return totalStoreVisits; }
    public void setTotalStoreVisits(Integer totalStoreVisits) { this.totalStoreVisits = totalStoreVisits; }

    public Double getAvgCompletionRate() { return avgCompletionRate; }
    public void setAvgCompletionRate(Double avgCompletionRate) { this.avgCompletionRate = avgCompletionRate; }

    public Double getAvgCpl() { return avgCpl; }
    public void setAvgCpl(Double avgCpl) { this.avgCpl = avgCpl; }

    public String getFormattedAvgCpl() { return formattedAvgCpl; }
    public void setFormattedAvgCpl(String formattedAvgCpl) { this.formattedAvgCpl = formattedAvgCpl; }

    public Double getTotalGmv() { return totalGmv; }
    public void setTotalGmv(Double totalGmv) { this.totalGmv = totalGmv; }

    public String getFormattedTotalGmv() { return formattedTotalGmv; }
    public void setFormattedTotalGmv(String formattedTotalGmv) { this.formattedTotalGmv = formattedTotalGmv; }

    public Double getOverallRoi() { return overallRoi; }
    public void setOverallRoi(Double overallRoi) { this.overallRoi = overallRoi; }

    public Double getMonthlyGrowthRatePercent() { return monthlyGrowthRatePercent; }
    public void setMonthlyGrowthRatePercent(Double monthlyGrowthRatePercent) { this.monthlyGrowthRatePercent = monthlyGrowthRatePercent; }

    public String getTopPlatform() { return topPlatform; }
    public void setTopPlatform(String topPlatform) { this.topPlatform = topPlatform; }

    public Double getTopPlatformSharePercent() { return topPlatformSharePercent; }
    public void setTopPlatformSharePercent(Double topPlatformSharePercent) { this.topPlatformSharePercent = topPlatformSharePercent; }
}
