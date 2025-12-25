package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class CreateTestCaseDto {
    @Builder
    public record Response(
            Long id,
            String input,
            String output,
            @JsonProperty("is_public")
            Boolean isPublic
    ) {
    }
}
