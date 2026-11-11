package com.videoreach.video.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 视频异步渲染任务表实体 (vd_render_task)
 */
@TableName("vd_render_task")
public class RenderTask {

    @TableId(type = IdType.INPUT)
    private String id;

    private String projectId;
    private String tenantId;
    private Long merchantId;
    private String stage; // QUEUED, TTS_SYNTHESIS, SUBTITLE_ALIGN, FFMPEG_COMPOSE, COMPLETED, FAILED
    private Integer progress;
    private String stageMessage;
    private String errorMessage;
    private String outputVideoUrl;
    private OffsetDateTime startedAt;
    private OffsetDateTime completedAt;
    private Double durationSeconds;
    private OffsetDateTime createdAt;

    public RenderTask() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }

    public Integer getProgress() { return progress; }
    public void setProgress(Integer progress) { this.progress = progress; }

    public String getStageMessage() { return stageMessage; }
    public void setStageMessage(String stageMessage) { this.stageMessage = stageMessage; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public String getOutputVideoUrl() { return outputVideoUrl; }
    public void setOutputVideoUrl(String outputVideoUrl) { this.outputVideoUrl = outputVideoUrl; }

    public OffsetDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(OffsetDateTime startedAt) { this.startedAt = startedAt; }

    public OffsetDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(OffsetDateTime completedAt) { this.completedAt = completedAt; }

    public Double getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(Double durationSeconds) { this.durationSeconds = durationSeconds; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
