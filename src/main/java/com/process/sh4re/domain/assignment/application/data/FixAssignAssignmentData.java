package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

import java.util.Date;

public class FixAssignAssignmentData {
    @Builder
    public record Command(
            Date deadline
    ) {
    }
}
