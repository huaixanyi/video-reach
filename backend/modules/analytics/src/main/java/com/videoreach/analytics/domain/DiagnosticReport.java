package com.videoreach.analytics.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 低效视频留存诊断与归因分析实体
 */
@TableName("opt_diagnostic_report")
public class DiagnosticReport {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long merchantId;
    private Long videoId;
    private String videoTitle;
    private String platform;
    private Integer dropoffPointSec;

    @TableField("retention_5s_rate")
    private BigDecimal retention5sRate;
    private BigDecimal completionRate;
    private String diagnosticType;
    private String issueDescription;
    private String optimizationSuggestion;
    private String rewrittenHook;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public DiagnosticReport() {}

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

    public Long getVideoId() {
        return videoId;
    }

    public void setVideoId(Long videoId) {
        this.videoId = videoId;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public Integer getDropoffPointSec() {
        return dropoffPointSec;
    }

    public void setDropoffPointSec(Integer dropoffPointSec) {
        this.dropoffPointSec = dropoffPointSec;
    }

    public BigDecimal getRetention5sRate() {
        return retention5sRate;
    }

    public void setRetention5sRate(BigDecimal retention5sRate) {
        this.retention5sRate = retention5sRate;
    }

    public BigDecimal getCompletionRate() {
        return completionRate;
    }

    public void setCompletionRate(BigDecimal completionRate) {
        this.completionRate = completionRate;
    }

    public String getDiagnosticType() {
        return diagnosticType;
    }

    public void setDiagnosticType(String diagnosticType) {
        this.diagnosticType = diagnosticType;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getOptimizationSuggestion() {
        return optimizationSuggestion;
    }

    public void setOptimizationSuggestion(String optimizationSuggestion) {
        this.optimizationSuggestion = optimizationSuggestion;
    }

    public String getRewrittenHook() {
        return rewrittenHook;
    }

    public void setRewrittenHook(String rewrittenHook) {
        this.rewrittenHook = rewrittenHook;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
