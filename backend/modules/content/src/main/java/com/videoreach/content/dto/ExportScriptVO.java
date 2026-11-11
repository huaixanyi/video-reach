package com.videoreach.content.dto;

import java.io.Serializable;

public class ExportScriptVO implements Serializable {

    private Long scriptId;
    private String title;
    private String version;
    private String format; // "MARKDOWN" or "JSON"
    private String content; // The serialized markdown or json string

    public ExportScriptVO() {}

    public ExportScriptVO(Long scriptId, String title, String version, String format, String content) {
        this.scriptId = scriptId;
        this.title = title;
        this.version = version;
        this.format = format;
        this.content = content;
    }

    public Long getScriptId() { return scriptId; }
    public void setScriptId(Long scriptId) { this.scriptId = scriptId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
