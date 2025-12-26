package com.process.sh4re.domain.handout.presentation.dto;

import lombok.Builder;

public class DeleteHandoutDto {

    @Builder
    public record Response(
            Long id
    ) {}
}
