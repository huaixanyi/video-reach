package com.videoreach.billing.dto;

import jakarta.validation.constraints.NotBlank;

public class UpgradePlanDTO {

    @NotBlank(message = "套餐代码不能为空")
    private String planCode;

    @NotBlank(message = "计费周期不能为空")
    private String billingCycle; // MONTHLY or ANNUAL

    @NotBlank(message = "支付渠道不能为空")
    private String payChannel;

    public UpgradePlanDTO() {
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public String getPayChannel() {
        return payChannel;
    }

    public void setPayChannel(String payChannel) {
        this.payChannel = payChannel;
    }
}
