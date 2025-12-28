package com.process.sh4re.domain.handout.presentation.dto;

import lombok.Builder;

public class GetHandoutFileAccessDto {

    @Builder
    public record Response(
            Long id,
            String title,
            String filename,
            String contentType,
            Long size,
            String downloadUrl
    ) {}
}
