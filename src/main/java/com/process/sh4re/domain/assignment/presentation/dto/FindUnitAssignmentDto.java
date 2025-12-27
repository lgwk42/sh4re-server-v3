package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class FindUnitAssignmentDto {
    @Builder
    public record Response(
            @JsonProperty("unit_id")
            Long unitId,
            @JsonProperty("unit_name")
            String unitName,
            @JsonProperty("order_index")
            Integer orderIndex,
            FindAssignmentsShallowDto.Response assignments
    ) {
    }
}
