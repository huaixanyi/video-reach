package com.videoreach.content.dto;

import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

public class ScheduleTopicDTO {

    @NotNull(message = "排期发布时间不能为空")
    private OffsetDateTime scheduledPublishTime;

    private String targetPlatform;

    public ScheduleTopicDTO() {}

    public OffsetDateTime getScheduledPublishTime() { return scheduledPublishTime; }
    public void setScheduledPublishTime(OffsetDateTime scheduledPublishTime) { this.scheduledPublishTime = scheduledPublishTime; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }
}
