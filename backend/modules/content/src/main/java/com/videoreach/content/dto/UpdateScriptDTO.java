package com.videoreach.content.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class UpdateScriptDTO implements Serializable {

    private String title;
    private String versionName;
    private String targetPlatform;
    private String bgmSuggestion;
    private String aspectRatio;
    private String hookText;
    private String bodyText;
    private String ctaText;
    private List<UpdateScriptSceneDTO> scenes = new ArrayList<>();

    public UpdateScriptDTO() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getVersionName() { return versionName; }
    public void setVersionName(String versionName) { this.versionName = versionName; }

    public String getTargetPlatform() { return targetPlatform; }
    public void setTargetPlatform(String targetPlatform) { this.targetPlatform = targetPlatform; }

    public String getBgmSuggestion() { return bgmSuggestion; }
    public void setBgmSuggestion(String bgmSuggestion) { this.bgmSuggestion = bgmSuggestion; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getHookText() { return hookText; }
    public void setHookText(String hookText) { this.hookText = hookText; }

    public String getBodyText() { return bodyText; }
    public void setBodyText(String bodyText) { this.bodyText = bodyText; }

    public String getCtaText() { return ctaText; }
    public void setCtaText(String ctaText) { this.ctaText = ctaText; }

    public List<UpdateScriptSceneDTO> getScenes() { return scenes; }
    public void setScenes(List<UpdateScriptSceneDTO> scenes) { this.scenes = scenes; }
}
