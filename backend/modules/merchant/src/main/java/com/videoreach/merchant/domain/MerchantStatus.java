package com.videoreach.merchant.domain;

/**
 * 商家生命周期状态
 * 状态机流转：
 * DRAFT -> PENDING_REVIEW -> ACTIVE -> SUSPENDED -> ARCHIVED
 */
public enum MerchantStatus {
    DRAFT("草稿"),
    PENDING_REVIEW("待审核"),
    ACTIVE("正常运营"),
    SUSPENDED("已暂停"),
    ARCHIVED("已归档");

    private final String description;

    MerchantStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean canTransitionTo(MerchantStatus target) {
        if (this == target) {
            return true;
        }
        return switch (this) {
            case DRAFT -> target == PENDING_REVIEW || target == ACTIVE || target == ARCHIVED;
            case PENDING_REVIEW -> target == ACTIVE || target == DRAFT || target == ARCHIVED;
            case ACTIVE -> target == SUSPENDED || target == ARCHIVED;
            case SUSPENDED -> target == ACTIVE || target == ARCHIVED;
            case ARCHIVED -> false; // 归档为终态
        };
    }
}
