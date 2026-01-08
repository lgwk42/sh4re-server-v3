package com.process.sh4re.domain.assignment.application.data.legacy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Date;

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
