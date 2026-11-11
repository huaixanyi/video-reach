package com.videoreach.crm.dto;

import jakarta.validation.constraints.NotNull;

/**
 * 门店/顾问派发请求DTO
 */
public class AssignLeadDTO {

    @NotNull(message = "门店ID不能为空")
    private Long storeId;

    private String storeName;

    private String assignedStaff;

    public AssignLeadDTO() {}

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

    public String getAssignedStaff() {
        return assignedStaff;
    }

    public void setAssignedStaff(String assignedStaff) {
        this.assignedStaff = assignedStaff;
    }
}
