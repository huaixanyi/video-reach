package com.videoreach.crm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 创建跟进轨迹请求DTO
 */
public class CreateFollowUpDTO {

    @NotBlank(message = "跟进人不能为空")
    private String operatorName;

    @NotBlank(message = "跟进方式不能为空")
    private String followType; // CALL / WECHAT / DM_REPLY / STORE_VISIT

    @NotBlank(message = "跟进内容不能为空")
    private String content;

    @NotBlank(message = "流转目标状态不能为空")
    private String nextStatus; // CONTACTED / RESERVED / VISITED / WON / LOST

    private LocalDateTime reservedTime; // 若预约到店，可传预约时间

    public CreateFollowUpDTO() {}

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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getNextStatus() {
        return nextStatus;
    }

    public void setNextStatus(String nextStatus) {
        this.nextStatus = nextStatus;
    }

    public LocalDateTime getReservedTime() {
        return reservedTime;
    }

    public void setReservedTime(LocalDateTime reservedTime) {
        this.reservedTime = reservedTime;
    }
}
