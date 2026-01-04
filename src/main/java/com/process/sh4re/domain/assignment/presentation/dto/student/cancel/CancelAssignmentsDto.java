package com.process.sh4re.domain.assignment.presentation.dto.student.cancel;

import lombok.Builder;

public class CancelAssignmentsDto {
    @Builder
    public record Response(
            Long id
    ) {
    }
}
