package com.videoreach.publishing.review.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

public class ReviewOrderVO implements Serializable {

    private String id;
    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String projectId;
    private String title;
    private String videoUrl;
    private String coverUrl;
    private Double duration;
    private String formattedDuration;
    private String voiceoverText;

    // 第一层：AI 文本事实核对
    private String factCheckStatus;
    private String factCheckStatusLabel;
    private Integer factCheckScore;
    private Map<String, Object> factCheckDetails;

    // 第二层：合规机审
    private String complianceStatus;
    private String complianceStatusLabel;
    private List<Map<String, Object>> violationWords;
    private String sensitiveLevel;

    // 第三层：终审
    private Boolean aiLabelApplied;
    private String reviewStatus;
    private String reviewStatusLabel;
    private String reviewerId;
    private String reviewerName;
    private String reviewComment;
    private OffsetDateTime reviewedAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public ReviewOrderVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public Double getDuration() { return duration; }
    public void setDuration(Double duration) { this.duration = duration; }

    public String getFormattedDuration() { return formattedDuration; }
    public void setFormattedDuration(String formattedDuration) { this.formattedDuration = formattedDuration; }

    public String getVoiceoverText() { return voiceoverText; }
    public void setVoiceoverText(String voiceoverText) { this.voiceoverText = voiceoverText; }

    public String getFactCheckStatus() { return factCheckStatus; }
    public void setFactCheckStatus(String factCheckStatus) { this.factCheckStatus = factCheckStatus; }

    public String getFactCheckStatusLabel() { return factCheckStatusLabel; }
    public void setFactCheckStatusLabel(String factCheckStatusLabel) { this.factCheckStatusLabel = factCheckStatusLabel; }

    public Integer getFactCheckScore() { return factCheckScore; }
    public void setFactCheckScore(Integer factCheckScore) { this.factCheckScore = factCheckScore; }

    public Map<String, Object> getFactCheckDetails() { return factCheckDetails; }
    public void setFactCheckDetails(Map<String, Object> factCheckDetails) { this.factCheckDetails = factCheckDetails; }

    public String getComplianceStatus() { return complianceStatus; }
    public void setComplianceStatus(String complianceStatus) { this.complianceStatus = complianceStatus; }

    public String getComplianceStatusLabel() { return complianceStatusLabel; }
    public void setComplianceStatusLabel(String complianceStatusLabel) { this.complianceStatusLabel = complianceStatusLabel; }

    public List<Map<String, Object>> getViolationWords() { return violationWords; }
    public void setViolationWords(List<Map<String, Object>> violationWords) { this.violationWords = violationWords; }

    public String getSensitiveLevel() { return sensitiveLevel; }
    public void setSensitiveLevel(String sensitiveLevel) { this.sensitiveLevel = sensitiveLevel; }

    public Boolean getAiLabelApplied() { return aiLabelApplied; }
    public void setAiLabelApplied(Boolean aiLabelApplied) { this.aiLabelApplied = aiLabelApplied; }

    public String getReviewStatus() { return reviewStatus; }
    public void setReviewStatus(String reviewStatus) { this.reviewStatus = reviewStatus; }

    public String getReviewStatusLabel() { return reviewStatusLabel; }
    public void setReviewStatusLabel(String reviewStatusLabel) { this.reviewStatusLabel = reviewStatusLabel; }

    public String getReviewerId() { return reviewerId; }
    public void setReviewerId(String reviewerId) { this.reviewerId = reviewerId; }

    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }

    public String getReviewComment() { return reviewComment; }
    public void setReviewComment(String reviewComment) { this.reviewComment = reviewComment; }

    public OffsetDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(OffsetDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
