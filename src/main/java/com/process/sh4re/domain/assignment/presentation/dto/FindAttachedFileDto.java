package com.process.sh4re.domain.assignment.presentation.dto;

import lombok.Builder;

public class FindAttachedFileDto {
    @Builder
    public record Response(
            Long id,
            String title,
            String url
    ) {
    }
}
