package com.process.sh4re.domain.assignment.application.usecase.all;

import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.domain.entity.File;
import com.process.sh4re.domain.assignment.policy.FileUploadPolicy;
import com.process.sh4re.domain.assignment.repository.FileRepository;
import com.process.sh4re.global.s3.S3Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PresignAssignmentUseCase {
    private final S3Service s3Service;
    private final FileUploadPolicy fileUploadPolicy;
    private final FileRepository fileRepository;

    // 과제 업로드
    @Transactional
    public PresignAssignmentData.Result presignAssignment(PresignAssignmentData.Command command) {
        fileUploadPolicy.check(command);

        // S3 Presigned URL 생성
        List<String> result = s3Service.generatePresignedUploadUrl(
                command.title(),
                command.filename(),
                command.contentType(),
                command.size()
        );

        String uploadUrl = result.get(0);
        String fileKey = result.get(1);

        File file = File.builder()
                .title(command.title())
                .size(command.size())
                .fileKey(fileKey)
                .uploadUrl(uploadUrl)
                .build();

        fileRepository.save(file);

        return PresignAssignmentData.Result.builder()
                .uploadUrl(uploadUrl)
                .build();
    }
}