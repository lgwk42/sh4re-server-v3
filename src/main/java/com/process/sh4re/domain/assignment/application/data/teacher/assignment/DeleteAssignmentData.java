package com.process.sh4re.domain.assignment.application.data.teacher.assignment;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class DeleteAssignmentData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }
}
