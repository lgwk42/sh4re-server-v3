package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class DeleteCodeDto {

    @Builder
    public record Response(
            Long id
    ) {}
}
