package com.videoreach.media.infrastructure;

import io.minio.*;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class MinioStorageService {

    private static final Logger log = LoggerFactory.getLogger(MinioStorageService.class);

    @Value("${minio.endpoint:http://localhost:9000}")
    private String endpoint;

    @Value("${minio.access-key:minioadmin}")
    private String accessKey;

    @Value("${minio.secret-key:minioadminpassword}")
    private String secretKey;

    @Value("${minio.bucket-name:videoreach}")
    private String bucketName;

    private MinioClient minioClient;

    @PostConstruct
    public void init() {
        try {
            this.minioClient = MinioClient.builder()
                    .endpoint(endpoint)
                    .credentials(accessKey, secretKey)
                    .build();

            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                log.info("Initialized MinIO bucket: {}", bucketName);
            }
        } catch (Exception e) {
            log.warn("MinIO client initialization notice: {}", e.getMessage());
        }
    }

    public StorageResult uploadFile(String tenantId, Long merchantId, String originalFileName,
                                   InputStream stream, long size, String contentType) {
        String cleanTenant = (tenantId == null || tenantId.isBlank() || "default".equalsIgnoreCase(tenantId))
                ? "tenant_default" : tenantId;
        Long mId = merchantId != null ? merchantId : 1L;

        String yearMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        String safeName = originalFileName.replaceAll("[^a-zA-Z0-9._-]", "_");
        String storagePath = String.format("tenant/%s/merchant/%d/media/%s/%s_%s",
                cleanTenant, mId, yearMonth, UUID.randomUUID().toString().substring(0, 8), safeName);

        try {
            if (minioClient != null) {
                minioClient.putObject(
                        PutObjectArgs.builder()
                                .bucket(bucketName)
                                .object(storagePath)
                                .stream(stream, size, -1)
                                .contentType(contentType != null ? contentType : "application/octet-stream")
                                .build()
                );
            }
        } catch (Exception e) {
            log.warn("Failed to upload object to MinIO: {}", e.getMessage());
        }

        String fileUrl = String.format("%s/%s/%s", endpoint, bucketName, storagePath);
        return new StorageResult(storagePath, fileUrl);
    }

    public void deleteFile(String storagePath) {
        if (storagePath == null || minioClient == null) return;
        try {
            minioClient.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(bucketName)
                            .object(storagePath)
                            .build()
            );
        } catch (Exception e) {
            log.warn("Failed to remove object from MinIO: {}", e.getMessage());
        }
    }

    public static class StorageResult {
        private final String storagePath;
        private final String fileUrl;

        public StorageResult(String storagePath, String fileUrl) {
            this.storagePath = storagePath;
            this.fileUrl = fileUrl;
        }

        public String getStoragePath() { return storagePath; }
        public String getFileUrl() { return fileUrl; }
    }
}
