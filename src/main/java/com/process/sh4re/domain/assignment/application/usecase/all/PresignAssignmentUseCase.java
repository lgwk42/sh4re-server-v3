package com.process.sh4re.domain.assignment.application.usecase.all;

import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.policy.FileUploadPolicy;
import com.process.sh4re.global.s3.S3Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PresignAssignmentUseCase {
    private final S3Service s3Service;
    private final FileUploadPolicy fileUploadPolicy;

    // 과제 업로드
    @Transactional
    public PresignAssignmentData.Result presignAssignment(PresignAssignmentData.Command command) {
        fileUploadPolicy.check(command);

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
}