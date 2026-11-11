package com.videoreach.video.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class SubmitRenderTaskDTO implements Serializable {

    @NotBlank(message = "工程ID不能为空")
    private String projectId;

    private String voiceoverText;
    private String ttsVoice;
    private Double ttsSpeed;
    private String bgmTrack;
    private Double bgmVolume;
    private String watermarkText;
    private String subtitleStyle;

    public SubmitRenderTaskDTO() {}

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public String getVoiceoverText() { return voiceoverText; }
    public void setVoiceoverText(String voiceoverText) { this.voiceoverText = voiceoverText; }

    public String getTtsVoice() { return ttsVoice; }
    public void setTtsVoice(String ttsVoice) { this.ttsVoice = ttsVoice; }

    public Double getTtsSpeed() { return ttsSpeed; }
    public void setTtsSpeed(Double ttsSpeed) { this.ttsSpeed = ttsSpeed; }

    public String getBgmTrack() { return bgmTrack; }
    public void setBgmTrack(String bgmTrack) { this.bgmTrack = bgmTrack; }

    public Double getBgmVolume() { return bgmVolume; }
    public void setBgmVolume(Double bgmVolume) { this.bgmVolume = bgmVolume; }

    public String getWatermarkText() { return watermarkText; }
    public void setWatermarkText(String watermarkText) { this.watermarkText = watermarkText; }

    public String getSubtitleStyle() { return subtitleStyle; }
    public void setSubtitleStyle(String subtitleStyle) { this.subtitleStyle = subtitleStyle; }
}
