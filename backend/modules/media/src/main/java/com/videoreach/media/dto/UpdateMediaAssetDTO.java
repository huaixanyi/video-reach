package com.videoreach.media.dto;

import java.io.Serializable;
import java.util.List;

public class UpdateMediaAssetDTO implements Serializable {

    private String primaryCategory;
    private List<String> tags;
    private String copyrightStatus;
    private Boolean portraitAuthorized;
    private Boolean musicCommercialLicensed;

    public UpdateMediaAssetDTO() {}

    public String getPrimaryCategory() { return primaryCategory; }
    public void setPrimaryCategory(String primaryCategory) { this.primaryCategory = primaryCategory; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public String getCopyrightStatus() { return copyrightStatus; }
    public void setCopyrightStatus(String copyrightStatus) { this.copyrightStatus = copyrightStatus; }

    public Boolean getPortraitAuthorized() { return portraitAuthorized; }
    public void setPortraitAuthorized(Boolean portraitAuthorized) { this.portraitAuthorized = portraitAuthorized; }

    public Boolean getMusicCommercialLicensed() { return musicCommercialLicensed; }
    public void setMusicCommercialLicensed(Boolean musicCommercialLicensed) { this.musicCommercialLicensed = musicCommercialLicensed; }
}
