package com.process.sh4re.domain.handout.presentation.dto;

import lombok.Builder;

import java.util.List;

public class GetHandoutsListDto {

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
    public record Response(
            List<HandoutInfo> content,
            Integer page,
            Integer size,
            Long totalElements,
            Integer totalPages
    ) {}
}
