package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetHandoutDetailData {

    @Builder
    public record Command(
            Long handoutId
    ) {
        public static Command from(Long handoutId) {
            return Command.builder()
                    .handoutId(handoutId)
                    .build();
        }
    }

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
    public record Result(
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
