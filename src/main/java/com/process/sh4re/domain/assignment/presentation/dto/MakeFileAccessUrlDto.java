package com.process.sh4re.domain.assignment.presentation.dto;

import lombok.Builder;

public class MakeFileAccessUrlDto {
    @Builder
    public record Response(
            String url
    ) {
    }
}
