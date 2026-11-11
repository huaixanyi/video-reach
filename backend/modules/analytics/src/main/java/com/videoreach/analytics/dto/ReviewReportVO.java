package com.videoreach.analytics.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 复盘报告VO
 */
public class ReviewReportVO {
    private Long id;
    private Long merchantId;
    private String reportType;
    private String reportTypeName;
    private String reportTitle;
    private LocalDate cycleStart;
    private LocalDate cycleEnd;
    private Long totalViews;
    private String formattedTotalViews;
    private Integer totalLeads;
    private Integer totalStoreVisits;
    private BigDecimal totalGmv;
    private String formattedTotalGmv;
    private BigDecimal avgCpl;
    private BigDecimal overallRoi;
    private String keyAchievements;
    private String bottleneckAnalysis;
    private String nextStepActions;
    private LocalDateTime createdAt;

    public ReviewReportVO() {}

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

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getReportTypeName() {
        return reportTypeName;
    }

    public void setReportTypeName(String reportTypeName) {
        this.reportTypeName = reportTypeName;
    }

    public String getReportTitle() {
        return reportTitle;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public LocalDate getCycleStart() {
        return cycleStart;
    }

    public void setCycleStart(LocalDate cycleStart) {
        this.cycleStart = cycleStart;
    }

    public LocalDate getCycleEnd() {
        return cycleEnd;
    }

    public void setCycleEnd(LocalDate cycleEnd) {
        this.cycleEnd = cycleEnd;
    }

    public Long getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(Long totalViews) {
        this.totalViews = totalViews;
    }

    public String getFormattedTotalViews() {
        return formattedTotalViews;
    }

    public void setFormattedTotalViews(String formattedTotalViews) {
        this.formattedTotalViews = formattedTotalViews;
    }

    public Integer getTotalLeads() {
        return totalLeads;
    }

    public void setTotalLeads(Integer totalLeads) {
        this.totalLeads = totalLeads;
    }

    public Integer getTotalStoreVisits() {
        return totalStoreVisits;
    }

    public void setTotalStoreVisits(Integer totalStoreVisits) {
        this.totalStoreVisits = totalStoreVisits;
    }

    public BigDecimal getTotalGmv() {
        return totalGmv;
    }

    public void setTotalGmv(BigDecimal totalGmv) {
        this.totalGmv = totalGmv;
    }

    public String getFormattedTotalGmv() {
        return formattedTotalGmv;
    }

    public void setFormattedTotalGmv(String formattedTotalGmv) {
        this.formattedTotalGmv = formattedTotalGmv;
    }

    public BigDecimal getAvgCpl() {
        return avgCpl;
    }

    public void setAvgCpl(BigDecimal avgCpl) {
        this.avgCpl = avgCpl;
    }

    public BigDecimal getOverallRoi() {
        return overallRoi;
    }

    public void setOverallRoi(BigDecimal overallRoi) {
        this.overallRoi = overallRoi;
    }

    public String getKeyAchievements() {
        return keyAchievements;
    }

    public void setKeyAchievements(String keyAchievements) {
        this.keyAchievements = keyAchievements;
    }

    public String getBottleneckAnalysis() {
        return bottleneckAnalysis;
    }

    public void setBottleneckAnalysis(String bottleneckAnalysis) {
        this.bottleneckAnalysis = bottleneckAnalysis;
    }

    public String getNextStepActions() {
        return nextStepActions;
    }

    public void setNextStepActions(String nextStepActions) {
        this.nextStepActions = nextStepActions;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
