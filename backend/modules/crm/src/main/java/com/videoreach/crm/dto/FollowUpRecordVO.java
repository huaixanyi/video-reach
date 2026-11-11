package com.videoreach.crm.dto;

import java.time.LocalDateTime;

/**
 * 跟进轨迹展示VO
 */
public class FollowUpRecordVO {
    private Long id;
    private Long leadId;
    private String operatorName;
    private String followType;
    private String followTypeName;
    private String content;
    private String prevStatus;
    private String nextStatus;
    private String nextStatusName;
    private LocalDateTime createdAt;

    public FollowUpRecordVO() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLeadId() {
        return leadId;
    }

    public void setLeadId(Long leadId) {
        this.leadId = leadId;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getFollowType() {
        return followType;
    }

    public void setFollowType(String followType) {
        this.followType = followType;
    }

    public String getFollowTypeName() {
        return followTypeName;
    }

    public void setFollowTypeName(String followTypeName) {
        this.followTypeName = followTypeName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPrevStatus() {
        return prevStatus;
    }

    public void setPrevStatus(String prevStatus) {
        this.prevStatus = prevStatus;
    }

    public String getNextStatus() {
        return nextStatus;
    }

    public void setNextStatus(String nextStatus) {
        this.nextStatus = nextStatus;
    }

    public String getNextStatusName() {
        return nextStatusName;
    }

    public void setNextStatusName(String nextStatusName) {
        this.nextStatusName = nextStatusName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
