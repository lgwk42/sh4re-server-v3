package com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.FixAssignAssignmentData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class FixAssignAssignmentDto {
    public record Request(
            @NotNull(message = "마감기한은 필수 입력값입니다.")
            LocalDateTime deadline
    ) {
        public FixAssignAssignmentData.Command toCommand(Actor actor, Long id) {
            return FixAssignAssignmentData.Command.builder()
                    .actor(actor)
                    .id(id)
                    .deadline(deadline)
                    .build();
        }
    }
}
