package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

import java.util.List;

public class FindAssignmentsShallowData {
    @Builder
    public record Result(
            List<FindAssignmentShallowData.Result> assignments
    ) {
    }
}
