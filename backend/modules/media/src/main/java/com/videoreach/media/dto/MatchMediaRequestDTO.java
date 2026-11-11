package com.videoreach.media.dto;

import java.io.Serializable;

public class MatchMediaRequestDTO implements Serializable {

    private Long scriptId;
    private Integer sceneIndex;
    private String visualDescription; // 镜头画面描述 (Visual)
    private String shotType; // 景别要求 (微距特写, 中景运镜, 第一视角探店)
    private String primaryCategory; // 可选类别过滤
    private Integer limit = 4; // 推荐召回数量

    public MatchMediaRequestDTO() {}

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public Integer getSceneIndex() { return sceneIndex; }
    public void setSceneIndex(Integer sceneIndex) { this.sceneIndex = sceneIndex; }

    public String getVisualDescription() { return visualDescription; }
    public void setVisualDescription(String visualDescription) { this.visualDescription = visualDescription; }

    public String getShotType() { return shotType; }
    public void setShotType(String shotType) { this.shotType = shotType; }

    public String getPrimaryCategory() { return primaryCategory; }
    public void setPrimaryCategory(String primaryCategory) { this.primaryCategory = primaryCategory; }

    public Integer getLimit() { return limit; }
    public void setLimit(Integer limit) { this.limit = limit; }
}
