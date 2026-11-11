package com.videoreach.video.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class CreateProjectDTO implements Serializable {

    @NotBlank(message = "视频工程标题不能为空")
    private String title;

    private Long scriptId;
    private Long topicId;
    private Long merchantId;
    private Long storeId;
    private String aspectRatio = "9:16";
    private String resolution = "1080x1920";
    private Double fps = 60.0;
    private String bgmTrack = "upbeat_food";
    private Double bgmVolume = 0.18;
    private String ttsVoice = "zh-CN-YunxiNeural";
    private Double ttsSpeed = 1.15;
    private String watermarkText = "鹿鸣炭火烤肉 · 万达旗舰店";
    private String subtitleStyle = "COMMERCIAL_YELLOW";
    private String voiceoverText;

    public CreateProjectDTO() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public Long getTopicId() { return topicId; }
    public void setTopicId(Long topicId) { this.topicId = topicId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public Double getFps() { return fps; }
    public void setFps(Double fps) { this.fps = fps; }

    public String getBgmTrack() { return bgmTrack; }
    public void setBgmTrack(String bgmTrack) { this.bgmTrack = bgmTrack; }

    public Double getBgmVolume() { return bgmVolume; }
    public void setBgmVolume(Double bgmVolume) { this.bgmVolume = bgmVolume; }

    public String getTtsVoice() { return ttsVoice; }
    public void setTtsVoice(String ttsVoice) { this.ttsVoice = ttsVoice; }

    public Double getTtsSpeed() { return ttsSpeed; }
    public void setTtsSpeed(Double ttsSpeed) { this.ttsSpeed = ttsSpeed; }

    public String getWatermarkText() { return watermarkText; }
    public void setWatermarkText(String watermarkText) { this.watermarkText = watermarkText; }

    public String getSubtitleStyle() { return subtitleStyle; }
    public void setSubtitleStyle(String subtitleStyle) { this.subtitleStyle = subtitleStyle; }

    public String getVoiceoverText() { return voiceoverText; }
    public void setVoiceoverText(String voiceoverText) { this.voiceoverText = voiceoverText; }
}
