package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

import java.util.List;

public class UpdateHandoutData {

    @Builder
    public record AttachedFileInfo(
            Long id,
            String title
    ) {}

    @Builder
    public record Command(
            Long handoutId,
            String title,
            String description,
            Long subjectId,
            List<AttachedFileInfo> attachedFiles
    ) {}

    @Builder
    public record AttachedFileResult(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String accessUrl
    ) {}

    @Builder
    public record Result(
            Long id,
            String title,
            String description,
            Long subjectId,
            List<AttachedFileResult> attachedFiles
    ) {}
}
