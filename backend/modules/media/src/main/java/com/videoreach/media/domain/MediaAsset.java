package com.videoreach.media.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 素材资源主表实体 (md_media_asset)
 */
@TableName("md_media_asset")
public class MediaAsset {

    @TableId(type = IdType.INPUT)
    private String id;

    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String fileName;
    private String fileUrl;
    private String storagePath;
    private String fileType; // VIDEO, IMAGE, AUDIO
    private Long fileSize;
    private Integer duration;
    private Integer width;
    private Integer height;
    private Double fps;
    private String codec;
    private Long bitrate;
    private String aspectRatio;
    private String thumbnailUrl;
    private String primaryCategory;
    private String tags; // JSON string
    private String copyrightStatus; // COMMERCIAL_AUTHORIZED, ORIGINAL_OWNED, PORTRAIT_RELEASED, PENDING_REVIEW
    private LocalDate licenseExpireDate;
    private Boolean portraitAuthorized;
    private Boolean musicCommercialLicensed;
    @TableField(exist = false)
    private String embedding; // vector(768) string format "[0.1, 0.2, ...]"
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @TableField(exist = false)
    private List<MediaSlice> slices = new ArrayList<>();

    public MediaAsset() {}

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

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public Integer getWidth() { return width; }
    public void setWidth(Integer width) { this.width = width; }

    public Integer getHeight() { return height; }
    public void setHeight(Integer height) { this.height = height; }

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

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public String getCopyrightStatus() { return copyrightStatus; }
    public void setCopyrightStatus(String copyrightStatus) { this.copyrightStatus = copyrightStatus; }

    public LocalDate getLicenseExpireDate() { return licenseExpireDate; }
    public void setLicenseExpireDate(LocalDate licenseExpireDate) { this.licenseExpireDate = licenseExpireDate; }

    public Boolean getPortraitAuthorized() { return portraitAuthorized; }
    public void setPortraitAuthorized(Boolean portraitAuthorized) { this.portraitAuthorized = portraitAuthorized; }

    public Boolean getMusicCommercialLicensed() { return musicCommercialLicensed; }
    public void setMusicCommercialLicensed(Boolean musicCommercialLicensed) { this.musicCommercialLicensed = musicCommercialLicensed; }

    public String getEmbedding() { return embedding; }
    public void setEmbedding(String embedding) { this.embedding = embedding; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<MediaSlice> getSlices() { return slices; }
    public void setSlices(List<MediaSlice> slices) { this.slices = slices; }
}
