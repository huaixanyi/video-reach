package com.videoreach.publishing.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 矩阵社交平台授权账号实体 (pub_publish_account)
 */
@TableName("pub_publish_account")
public class PublishAccount {

    @TableId(type = IdType.INPUT)
    private String id;

    private String tenantId;
    private Long merchantId;
    private String platform; // DOUYIN, XIAOHONGSHU, CHANNELS, KUAISHOU, TIKTOK
    private String accountName;
    private String accountUid;
    private String accountAvatar;
    private String authStatus; // AUTHORIZED, EXPIRED, UNAUTHORIZED
    private OffsetDateTime tokenExpireAt;
    private Long fansCount;
    private Integer totalPublishCount;
    private Integer healthScore;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public PublishAccount() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }

    public String getAccountUid() { return accountUid; }
    public void setAccountUid(String accountUid) { this.accountUid = accountUid; }

    public String getAccountAvatar() { return accountAvatar; }
    public void setAccountAvatar(String accountAvatar) { this.accountAvatar = accountAvatar; }

    public String getAuthStatus() { return authStatus; }
    public void setAuthStatus(String authStatus) { this.authStatus = authStatus; }

    public OffsetDateTime getTokenExpireAt() { return tokenExpireAt; }
    public void setTokenExpireAt(OffsetDateTime tokenExpireAt) { this.tokenExpireAt = tokenExpireAt; }

    public Long getFansCount() { return fansCount; }
    public void setFansCount(Long fansCount) { this.fansCount = fansCount; }

    public Integer getTotalPublishCount() { return totalPublishCount; }
    public void setTotalPublishCount(Integer totalPublishCount) { this.totalPublishCount = totalPublishCount; }

    public Integer getHealthScore() { return healthScore; }
    public void setHealthScore(Integer healthScore) { this.healthScore = healthScore; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
