package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

public class CancelAssignmentsData {
    @Builder
    public record Result(
            Long id
    ) {
    }
}
