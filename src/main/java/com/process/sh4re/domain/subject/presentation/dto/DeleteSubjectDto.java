package com.process.sh4re.domain.subject.presentation.dto;

import lombok.Builder;

public class DeleteSubjectDto {
    @Builder
    public record Response(
            Long id
    ) {
    }
}
