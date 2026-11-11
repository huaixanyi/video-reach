package com.videoreach.publishing.dto;

import java.io.Serializable;
import java.time.OffsetDateTime;

public class PublishAccountVO implements Serializable {

    private String id;
    private String platform;
    private String platformLabel;
    private String accountName;
    private String accountUid;
    private String accountAvatar;
    private String authStatus;
    private String authStatusLabel;
    private OffsetDateTime tokenExpireAt;
    private Long fansCount;
    private String formattedFansCount;
    private Integer totalPublishCount;
    private Integer healthScore;
    private OffsetDateTime createdAt;

    public PublishAccountVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    public String getPlatformLabel() { return platformLabel; }
    public void setPlatformLabel(String platformLabel) { this.platformLabel = platformLabel; }

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }

    public String getAccountUid() { return accountUid; }
    public void setAccountUid(String accountUid) { this.accountUid = accountUid; }

    public String getAccountAvatar() { return accountAvatar; }
    public void setAccountAvatar(String accountAvatar) { this.accountAvatar = accountAvatar; }

    public String getAuthStatus() { return authStatus; }
    public void setAuthStatus(String authStatus) { this.authStatus = authStatus; }

    public String getAuthStatusLabel() { return authStatusLabel; }
    public void setAuthStatusLabel(String authStatusLabel) { this.authStatusLabel = authStatusLabel; }

    public OffsetDateTime getTokenExpireAt() { return tokenExpireAt; }
    public void setTokenExpireAt(OffsetDateTime tokenExpireAt) { this.tokenExpireAt = tokenExpireAt; }

    public Long getFansCount() { return fansCount; }
    public void setFansCount(Long fansCount) { this.fansCount = fansCount; }

    public String getFormattedFansCount() { return formattedFansCount; }
    public void setFormattedFansCount(String formattedFansCount) { this.formattedFansCount = formattedFansCount; }

    public Integer getTotalPublishCount() { return totalPublishCount; }
    public void setTotalPublishCount(Integer totalPublishCount) { this.totalPublishCount = totalPublishCount; }

    public Integer getHealthScore() { return healthScore; }
    public void setHealthScore(Integer healthScore) { this.healthScore = healthScore; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
