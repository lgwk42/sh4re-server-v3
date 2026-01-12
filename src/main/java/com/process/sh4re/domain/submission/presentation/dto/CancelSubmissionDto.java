package com.process.sh4re.domain.submission.presentation.dto;

import lombok.Builder;

public class CancelSubmissionDto {
    @Builder
    public record Response(
            Long id
    ) {
    }
}
