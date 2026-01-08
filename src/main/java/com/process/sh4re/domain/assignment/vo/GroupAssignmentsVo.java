package com.process.sh4re.domain.assignment.vo;

import java.time.LocalDateTime;
import java.util.List;

public record GroupAssignmentsVo(
        List<GroupAssignment> groupAssignments
) {
    public record GroupAssignment(
            Long id,
            Long subjectId,
            Long unitId,
            String title,
            String description,
            LocalDateTime deadline,
            LocalDateTime createdAt
    ) {}
}