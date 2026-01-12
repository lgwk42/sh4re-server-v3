package com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.AssignAssignmentData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class AssignAssignmentDto {
    public record Request(
            @NotNull(message = "마감일은 필수입니다.")
            LocalDateTime deadline
    ) {
        public AssignAssignmentData.Command toCommand(Actor actor, Long assignmentId, Long groupId) {
            return AssignAssignmentData.Command.builder()
                    .actor(actor)
                    .assignmentId(assignmentId)
                    .groupId(groupId)
                    .deadline(deadline)
                    .build();
        }
    }
}
