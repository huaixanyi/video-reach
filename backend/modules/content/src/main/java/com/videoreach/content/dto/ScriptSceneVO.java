package com.videoreach.content.dto;

import java.io.Serializable;

public class ScriptSceneVO implements Serializable {

    private Long id;
    private Long scriptId;
    private Integer sceneIndex;
    private String sceneTitle;
    private Integer duration;
    private String shot;
    private String visual;
    private String voiceover;
    private String subtitle;
    private String cameraMovement;
    private String transition;

    public ScriptSceneVO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public Integer getSceneIndex() { return sceneIndex; }
    public void setSceneIndex(Integer sceneIndex) { this.sceneIndex = sceneIndex; }

    public String getSceneTitle() { return sceneTitle; }
    public void setSceneTitle(String sceneTitle) { this.sceneTitle = sceneTitle; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getShot() { return shot; }
    public void setShot(String shot) { this.shot = shot; }

    public String getVisual() { return visual; }
    public void setVisual(String visual) { this.visual = visual; }

    public String getVoiceover() { return voiceover; }
    public void setVoiceover(String voiceover) { this.voiceover = voiceover; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getCameraMovement() { return cameraMovement; }
    public void setCameraMovement(String cameraMovement) { this.cameraMovement = cameraMovement; }

    public String getTransition() { return transition; }
    public void setTransition(String transition) { this.transition = transition; }
}
