package com.videoreach.publishing.review.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 审核操作审计日志实体 (rv_audit_log)
 */
@TableName("rv_audit_log")
public class AuditLog {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String reviewOrderId;
    private String operatorId;
    private String operatorName;
    private String action; // SUBMIT, AI_AUTO_CHECK, MANUAL_APPROVE, MANUAL_REJECT, RE_EDIT
    private String remark;
    private OffsetDateTime createdAt;

    public AuditLog() {}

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

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
