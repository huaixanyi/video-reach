package com.videoreach.media.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class MediaAssetVO implements Serializable {

    private String id;
    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String fileName;
    private String fileUrl;
    private String storagePath;
    private String fileType;
    private Long fileSize;
    private String formattedSize; // e.g. "24.5 MB"
    private Integer duration;
    private String formattedDuration; // e.g. "00:12"
    private Integer width;
    private Integer height;
    private String resolution; // e.g. "1080 x 1920"
    private Double fps;
    private String codec;
    private Long bitrate;
    private String aspectRatio;
    private String thumbnailUrl;
    private String primaryCategory;
    private List<String> tags = new ArrayList<>();
    private String copyrightStatus;
    private String copyrightStatusLabel;
    private LocalDate licenseExpireDate;
    private Boolean portraitAuthorized;
    private Boolean musicCommercialLicensed;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<MediaSliceVO> slices = new ArrayList<>();

    public MediaAssetVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getStoragePath() { return storagePath; }
    public void setStoragePath(String storagePath) { this.storagePath = storagePath; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public String getFormattedSize() { return formattedSize; }
    public void setFormattedSize(String formattedSize) { this.formattedSize = formattedSize; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getFormattedDuration() { return formattedDuration; }
    public void setFormattedDuration(String formattedDuration) { this.formattedDuration = formattedDuration; }

    public Integer getWidth() { return width; }
    public void setWidth(Integer width) { this.width = width; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public Double getFps() { return fps; }
    public void setFps(Double fps) { this.fps = fps; }

    public String getCodec() { return codec; }
    public void setCodec(String codec) { this.codec = codec; }

    public Long getBitrate() { return bitrate; }
    public void setBitrate(Long bitrate) { this.bitrate = bitrate; }

    public String getAspectRatio() { return aspectRatio; }
    public void setAspectRatio(String aspectRatio) { this.aspectRatio = aspectRatio; }

    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }

    public String getPrimaryCategory() { return primaryCategory; }
    public void setPrimaryCategory(String primaryCategory) { this.primaryCategory = primaryCategory; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public String getCopyrightStatus() { return copyrightStatus; }
    public void setCopyrightStatus(String copyrightStatus) { this.copyrightStatus = copyrightStatus; }

    public String getCopyrightStatusLabel() { return copyrightStatusLabel; }
    public void setCopyrightStatusLabel(String copyrightStatusLabel) { this.copyrightStatusLabel = copyrightStatusLabel; }

    public LocalDate getLicenseExpireDate() { return licenseExpireDate; }
    public void setLicenseExpireDate(LocalDate licenseExpireDate) { this.licenseExpireDate = licenseExpireDate; }

    public Boolean getPortraitAuthorized() { return portraitAuthorized; }
    public void setPortraitAuthorized(Boolean portraitAuthorized) { this.portraitAuthorized = portraitAuthorized; }

    public Boolean getMusicCommercialLicensed() { return musicCommercialLicensed; }
    public void setMusicCommercialLicensed(Boolean musicCommercialLicensed) { this.musicCommercialLicensed = musicCommercialLicensed; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<MediaSliceVO> getSlices() { return slices; }
    public void setSlices(List<MediaSliceVO> slices) { this.slices = slices; }
}
