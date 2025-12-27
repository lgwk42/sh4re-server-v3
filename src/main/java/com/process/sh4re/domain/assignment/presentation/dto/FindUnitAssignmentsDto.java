package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

public class FindUnitAssignmentsDto {
    @Builder
    public record Response(
            @JsonProperty("unit_assignments")
            List<FindUnitAssignmentDto.Response> unitAssignments
    ) {
    }
}
