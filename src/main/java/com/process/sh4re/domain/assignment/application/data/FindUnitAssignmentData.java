package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

public class FindUnitAssignmentData {
    @Builder
    public record Result(
            Long unitId,
            String unitName,
            Integer orderIndex,
            FindAssignmentsShallowData.Result assignments
    ) {
    }
}
