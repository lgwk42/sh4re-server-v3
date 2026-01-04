package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

import java.util.Date;

public class AssignAssignmentData {
    @Builder
    public record Command(
            Integer classNumber,
            Date deadline
    ) {
    }
}
