package com.process.sh4re.domain.code.presentation.dto;

import lombok.Builder;

public class DeleteCommentDto {

    @Builder
    public record Response(
            Long id
    ) {}
}
