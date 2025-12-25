package com.process.sh4re.domain.assignment.presentation.dto;

import lombok.Builder;

import java.util.List;

public class FindAssignmentsShallowDto {
    @Builder
    public record Response(
            List<FindAssignmentShallowDto.Response> assignments
    ) {
    }
}
