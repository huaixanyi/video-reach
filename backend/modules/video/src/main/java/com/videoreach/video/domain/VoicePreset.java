package com.videoreach.video.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("vd_voice_preset")
public class VoicePreset {

    @TableId(type = IdType.INPUT)
    private String id;
    private String voiceId;
    private String name;
    private String gender;
    private String styleTag;
    private String description;
    private String sampleText;
    private Double recommendedSpeed;

    public VoicePreset() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getVoiceId() { return voiceId; }
    public void setVoiceId(String voiceId) { this.voiceId = voiceId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getStyleTag() { return styleTag; }
    public void setStyleTag(String styleTag) { this.styleTag = styleTag; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSampleText() { return sampleText; }
    public void setSampleText(String sampleText) { this.sampleText = sampleText; }

    public Double getRecommendedSpeed() { return recommendedSpeed; }
    public void setRecommendedSpeed(Double recommendedSpeed) { this.recommendedSpeed = recommendedSpeed; }
}
