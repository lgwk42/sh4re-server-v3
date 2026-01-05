package com.process.sh4re.domain.assignment.application.usecase.all;

import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.global.s3.S3Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PresignAssignmentUseCase {
    private final S3Service s3Service;

    // 과제 업로드
    @Transactional
    public PresignAssignmentData.Result presignAssignment(PresignAssignmentData.Command command) {
        // 파일 크기 검증 (예: 100MB 제한)
        validateFileSize(command.size());

        // S3 Presigned URL 생성
        String uploadUrl = s3Service.generatePresignedUploadUrl(
                command.title(),
                command.filename(),
                command.contentType(),
                command.size()
        );

        return PresignAssignmentData.Result.builder()
                .uploadUrl(uploadUrl)
                .build();
    }

    private void validateFileSize(Integer size) {
        final int MAX_FILE_SIZE = 100 * 1024 * 1024; // 100MB

        if (size == null || size <= 0) {
            throw new IllegalArgumentException("파일 크기는 0보다 커야 합니다.");
        }

        if (size > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(
                    String.format("파일 크기는 %dMB를 초과할 수 없습니다.", MAX_FILE_SIZE / 1024 / 1024));
        }
    }
}