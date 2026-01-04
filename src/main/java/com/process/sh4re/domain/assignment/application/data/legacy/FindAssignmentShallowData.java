package com.process.sh4re.domain.assignment.application.data.legacy;

import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Date;

public class FindAssignmentShallowData {
    @Builder
    public record Result(
            Long id,
            Long subjectId,
            Long unitId,
            String title,
            String description,
            LocalDateTime deadline,
            AssignmentStatus status,
            Date createdAt
    ) {
    }
}
