package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

public class CreateHandoutFilePresignData {

    @Builder
    public record Command(
            String title,
            String filename,
            String contentType,
            Long size
    ) {}

    @Builder
    public record Result(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String uploadUrl
    ) {}
}
