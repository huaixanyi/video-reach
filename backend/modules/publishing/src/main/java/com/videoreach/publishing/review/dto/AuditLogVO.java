package com.videoreach.publishing.review.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class AuditLogVO implements Serializable {

    private Long id;
    private String reviewOrderId;
    private String operatorId;
    private String operatorName;
    private String action;
    private String actionLabel;
    private String remark;
    private OffsetDateTime createdAt;

    public AuditLogVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReviewOrderId() { return reviewOrderId; }
    public void setReviewOrderId(String reviewOrderId) { this.reviewOrderId = reviewOrderId; }

    public String getOperatorId() { return operatorId; }
    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getActionLabel() { return actionLabel; }
    public void setActionLabel(String actionLabel) { this.actionLabel = actionLabel; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
