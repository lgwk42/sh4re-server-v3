package com.process.sh4re.domain.handout.presentation.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetHandoutDetailDto {

    @Builder
    public record AttachedFileInfo(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String accessUrl
    ) {}

    @Builder
    public record SubjectInfo(
            Long id,
            String name,
            Integer grade,
            Integer classNumber
    ) {}

    @Builder
    public record Response(
            Long id,
            String title,
            String description,
            List<AttachedFileInfo> attachedFiles,
            Long authorId,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            SubjectInfo subject
    ) {}
}
