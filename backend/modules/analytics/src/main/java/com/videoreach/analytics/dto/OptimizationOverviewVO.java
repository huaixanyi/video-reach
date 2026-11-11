package com.videoreach.analytics.dto;

import java.math.BigDecimal;

/**
 * 运营优化概览统计VO
 */
public class OptimizationOverviewVO {
    private Integer totalViralPatterns;
    private Integer syncedKnowledgeCount;
    private Integer totalDiagnostics;
    private Integer pendingDiagnostics;
    private Integer totalStrategies;
    private Integer acceptedStrategies;
    private BigDecimal strategyAcceptRate;
    private BigDecimal avgGoldenRetentionRate;

    public OptimizationOverviewVO() {}

    public Integer getTotalViralPatterns() {
        return totalViralPatterns;
    }

    public void setTotalViralPatterns(Integer totalViralPatterns) {
        this.totalViralPatterns = totalViralPatterns;
    }

    public Integer getSyncedKnowledgeCount() {
        return syncedKnowledgeCount;
    }

    public void setSyncedKnowledgeCount(Integer syncedKnowledgeCount) {
        this.syncedKnowledgeCount = syncedKnowledgeCount;
    }

    public Integer getTotalDiagnostics() {
        return totalDiagnostics;
    }

    public void setTotalDiagnostics(Integer totalDiagnostics) {
        this.totalDiagnostics = totalDiagnostics;
    }

    public Integer getPendingDiagnostics() {
        return pendingDiagnostics;
    }

    public void setPendingDiagnostics(Integer pendingDiagnostics) {
        this.pendingDiagnostics = pendingDiagnostics;
    }

    public Integer getTotalStrategies() {
        return totalStrategies;
    }

    public void setTotalStrategies(Integer totalStrategies) {
        this.totalStrategies = totalStrategies;
    }

    public Integer getAcceptedStrategies() {
        return acceptedStrategies;
    }

    public void setAcceptedStrategies(Integer acceptedStrategies) {
        this.acceptedStrategies = acceptedStrategies;
    }

    public BigDecimal getStrategyAcceptRate() {
        return strategyAcceptRate;
    }

    public void setStrategyAcceptRate(BigDecimal strategyAcceptRate) {
        this.strategyAcceptRate = strategyAcceptRate;
    }

    public BigDecimal getAvgGoldenRetentionRate() {
        return avgGoldenRetentionRate;
    }

    public void setAvgGoldenRetentionRate(BigDecimal avgGoldenRetentionRate) {
        this.avgGoldenRetentionRate = avgGoldenRetentionRate;
    }
}
