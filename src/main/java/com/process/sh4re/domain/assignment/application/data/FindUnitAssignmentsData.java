package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

import java.util.List;

public class FindUnitAssignmentsData {
    @Builder
    public record Result(
            List<FindUnitAssignmentData.Result> unitAssignments
    ) {
    }
}
