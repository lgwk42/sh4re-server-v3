package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import lombok.Builder;

import java.time.LocalDateTime;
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
            LocalDateTime deadline,
            String status,
            @JsonProperty("created_at")
            Date createdAt
    ) {
    }
}
