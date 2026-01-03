package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.Date;

public class FindAssignmentShallowDto {
    @Builder
    public record Response(
            Long id,
            @JsonProperty("subject_id")
            Long subjectId,
            @JsonProperty("unit_id")
            Long unitId,
            String title,
            String description,
            Date deadline,
            String status,
            @JsonProperty("created_at")
            Date createdAt
    ) {
    }
}
