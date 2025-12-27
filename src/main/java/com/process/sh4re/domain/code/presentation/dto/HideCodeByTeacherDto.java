package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class HideCodeByTeacherDto {

    @Builder
    public record Request(
            Long id,
            @JsonProperty("is_hidden")
            Boolean isHidden
    ) {

    }

    @Builder
    public record Response(
            Long id,
            @JsonProperty("is_hidden")
            Boolean isHidden
    ) {

    }
}
