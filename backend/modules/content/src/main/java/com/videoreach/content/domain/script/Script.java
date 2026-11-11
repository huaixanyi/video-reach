package com.videoreach.content.domain.script;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 短视频分镜头脚本主表实体 (ct_script)
 */
@TableName("ct_script")
public class Script {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String tenantId;
    private Long topicId;
    private Long merchantId;
    private Long storeId;
    private String title;
    private Integer duration;
    private String cta;
    private String version;
    private String versionName;
    private String targetPlatform;
    private String hookText;
    private String bodyText;
    private String ctaText;
    private String bgmSuggestion;
    private String aspectRatio;
    private String status;
    private Boolean factChecked;
    private String violatingWords;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @TableField(exist = false)
    private List<ScriptScene> scenes = new ArrayList<>();

    public Script() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getTopicId() { return topicId; }
    public void setTopicId(Long topicId) { this.topicId = topicId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getCta() { return cta; }
    public void setCta(String cta) { this.cta = cta; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getVersionName() { return versionName; }
    public void setVersionName(String versionName) { this.versionName = versionName; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }

    public String getHookText() { return hookText; }
    public void setHookText(String hookText) { this.hookText = hookText; }

    public String getBodyText() { return bodyText; }
    public void setBodyText(String bodyText) { this.bodyText = bodyText; }

    public String getCtaText() { return ctaText; }
    public void setCtaText(String ctaText) { this.ctaText = ctaText; }

    public String getBgmSuggestion() { return bgmSuggestion; }
    public void setBgmSuggestion(String bgmSuggestion) { this.bgmSuggestion = bgmSuggestion; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getFactChecked() { return factChecked; }
    public void setFactChecked(Boolean factChecked) { this.factChecked = factChecked; }

    public String getViolatingWords() { return violatingWords; }
    public void setViolatingWords(String violatingWords) { this.violatingWords = violatingWords; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<ScriptScene> getScenes() { return scenes; }
    public void setScenes(List<ScriptScene> scenes) { this.scenes = scenes; }
}
