package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

import java.util.List;

public class GetHandoutsListData {

    @Builder
    public record Command(
            Long subjectId,
            Integer page,
            Integer size
    ) {}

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
    public record HandoutInfo(
            Long id,
            String title,
            String description,
            Integer orderIndex,
            List<AttachedFileInfo> attachedFiles
    ) {}

    @Builder
    public record Result(
            List<HandoutInfo> content,
            Integer page,
            Integer size,
            Long totalElements,
            Integer totalPages
    ) {}
}
