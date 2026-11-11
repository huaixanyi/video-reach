package com.videoreach.publishing.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 视频发布流转与回执审计日志实体 (pub_publish_log)
 */
@TableName("pub_publish_log")
public class PublishLog {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String publishTaskId;
    private String operatorId;
    private String operatorName;
    private String action; // SCHEDULED, MANUAL_DISPATCH, API_DISPATCH, SUCCESS_CALLBACK, FAILED_CALLBACK, RETRY
    private String remark;
    private String payload; // JSON string
    private OffsetDateTime createdAt;

    public PublishLog() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPublishTaskId() { return publishTaskId; }
    public void setPublishTaskId(String publishTaskId) { this.publishTaskId = publishTaskId; }

    public String getOperatorId() { return operatorId; }
    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
