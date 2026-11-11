package com.videoreach.merchant.dto;

import jakarta.validation.constraints.NotBlank;

public class ChangeMerchantStatusDTO {

    @NotBlank(message = "目标状态不能为空")
    private String status;

    private String reason;

    public ChangeMerchantStatusDTO() {}

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
