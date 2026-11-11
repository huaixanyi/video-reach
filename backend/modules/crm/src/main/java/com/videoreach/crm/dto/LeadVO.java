package com.videoreach.crm.dto;

import java.time.LocalDateTime;

/**
 * 客户线索展示VO
 */
public class LeadVO {
    private Long id;
    private Long merchantId;
    private Long storeId;
    private String storeName;
    private String customerName;
    private String customerAvatar;
    private String customerPhone;
    private String channel;
    private String sourceType;
    private String sourceTypeName;
    private String sourceContent;
    private Long associatedVideoId;
    private String associatedVideoTitle;
    private String intentLevel;
    private String intentLevelName;
    private Integer intentScore;
    private String intentTags;
    private String budget;
    private String status;
    private String statusName;
    private String assignedStaff;
    private LocalDateTime reservedTime;
    private LocalDateTime lastFollowUpTime;
    private LocalDateTime createdAt;

    public LeadVO() {}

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

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerAvatar() {
        return customerAvatar;
    }

    public void setCustomerAvatar(String customerAvatar) {
        this.customerAvatar = customerAvatar;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getSourceTypeName() {
        return sourceTypeName;
    }

    public void setSourceTypeName(String sourceTypeName) {
        this.sourceTypeName = sourceTypeName;
    }

    public String getSourceContent() {
        return sourceContent;
    }

    public void setSourceContent(String sourceContent) {
        this.sourceContent = sourceContent;
    }

    public Long getAssociatedVideoId() {
        return associatedVideoId;
    }

    public void setAssociatedVideoId(Long associatedVideoId) {
        this.associatedVideoId = associatedVideoId;
    }

    public String getAssociatedVideoTitle() {
        return associatedVideoTitle;
    }

    public void setAssociatedVideoTitle(String associatedVideoTitle) {
        this.associatedVideoTitle = associatedVideoTitle;
    }

    public String getIntentLevel() {
        return intentLevel;
    }

    public void setIntentLevel(String intentLevel) {
        this.intentLevel = intentLevel;
    }

    public String getIntentLevelName() {
        return intentLevelName;
    }

    public void setIntentLevelName(String intentLevelName) {
        this.intentLevelName = intentLevelName;
    }

    public Integer getIntentScore() {
        return intentScore;
    }

    public void setIntentScore(Integer intentScore) {
        this.intentScore = intentScore;
    }

    public String getIntentTags() {
        return intentTags;
    }

    public void setIntentTags(String intentTags) {
        this.intentTags = intentTags;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getAssignedStaff() {
        return assignedStaff;
    }

    public void setAssignedStaff(String assignedStaff) {
        this.assignedStaff = assignedStaff;
    }

    public LocalDateTime getReservedTime() {
        return reservedTime;
    }

    public void setReservedTime(LocalDateTime reservedTime) {
        this.reservedTime = reservedTime;
    }

    public LocalDateTime getLastFollowUpTime() {
        return lastFollowUpTime;
    }

    public void setLastFollowUpTime(LocalDateTime lastFollowUpTime) {
        this.lastFollowUpTime = lastFollowUpTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
