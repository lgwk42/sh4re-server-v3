package com.process.sh4re.domain.assignment.application.data.teacher.groupassignment;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.time.LocalDateTime;

public class AssignAssignmentData {
    @Builder
    public record Command(
            Actor actor,
            Long assignmentId,
            Long groupId,
            LocalDateTime deadline
    ) {
    }
}
