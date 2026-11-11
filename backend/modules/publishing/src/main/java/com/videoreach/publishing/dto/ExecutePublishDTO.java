package com.videoreach.publishing.dto;

import java.io.Serializable;

public class ExecutePublishDTO implements Serializable {

    private String operatorId = "USR-OPERATOR-01";
    private String operatorName = "张运营主管";
    private String remark;
    private String platformPostId;
    private String platformPostUrl;

    public ExecutePublishDTO() {}

    public String getOperatorId() { return operatorId; }
    public void setOperatorId(String operatorId) { this.operatorId = operatorId; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getPlatformPostId() { return platformPostId; }
    public void setPlatformPostId(String platformPostId) { this.platformPostId = platformPostId; }

    public String getPlatformPostUrl() { return platformPostUrl; }
    public void setPlatformPostUrl(String platformPostUrl) { this.platformPostUrl = platformPostUrl; }
}
