package com.videoreach.video.dto;

import java.io.Serializable;

public class BgmTrackVO implements Serializable {

    private String id;
    private String trackId;
    private String name;
    private String category;
    private String tempo;
    private Double defaultVolume;
    private String commercialLicense;
    private Integer duration;

    public BgmTrackVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTempo() { return tempo; }
    public void setTempo(String tempo) { this.tempo = tempo; }

    public Double getDefaultVolume() { return defaultVolume; }
    public void setDefaultVolume(Double defaultVolume) { this.defaultVolume = defaultVolume; }

    public String getCommercialLicense() { return commercialLicense; }
    public void setCommercialLicense(String commercialLicense) { this.commercialLicense = commercialLicense; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
}
