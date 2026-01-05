package com.process.sh4re.global.s3;

import com.process.sh4re.domain.assignment.domain.enums.ContentType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;

import java.time.Duration;
import java.util.UUID;

@Service
public class S3Service {
    private final S3Presigner s3Presigner;

    @Value("${aws.s3.bucket}")
    private String bucketName;

    @Value("${aws.s3.upload-expiration:15}")
    private int uploadExpirationMinutes;

    public S3Service(S3Presigner s3Presigner) {
        this.s3Presigner = s3Presigner;
    }

    public String generatePresignedUploadUrl(
            String title,
            String filename,
            ContentType contentType,
            Integer size
    ) {
        String fileKey = generateFileKey(title, filename);
        String uploadUrl = createPresignedUploadUrl(fileKey, contentType, size);

        return uploadUrl;
    }

    private String generateFileKey(String title, String filename) {
        String sanitizedTitle = sanitizePathComponent(title);
        String uuid = UUID.randomUUID().toString();
        String extension = getFileExtension(filename);
        String filenameWithoutExt = getFilenameWithoutExtension(filename);

        return String.format("uploads/%s/%s-%s%s",
                sanitizedTitle,
                uuid,
                sanitizePathComponent(filenameWithoutExt),
                extension);
    }

    private String sanitizePathComponent(String component) {
        return component
                .replaceAll("[^a-zA-Z0-9가-힣-_.]", "-")
                .replaceAll("-+", "-")
                .trim();
    }

    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        return lastDotIndex > 0 ? filename.substring(lastDotIndex) : "";
    }

    private String getFilenameWithoutExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        return lastDotIndex > 0 ? filename.substring(0, lastDotIndex) : filename;
    }

    private String createPresignedUploadUrl(
            String fileKey,
            ContentType contentType,
            Integer size
    ) {
        try {
            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileKey)
                    .contentType(contentType.getMimeType())
                    .contentLength(size.longValue())
                    .build();

            PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofMinutes(uploadExpirationMinutes))
                    .putObjectRequest(putObjectRequest)
                    .build();

            PresignedPutObjectRequest presignedRequest = s3Presigner.presignPutObject(presignRequest);

            return presignedRequest.url().toString();
        } catch (Exception e) {
            throw new RuntimeException("S3 Presigned URL 생성에 실패했습니다.", e);
        }
    }
}