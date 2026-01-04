package com.process.sh4re.domain.assignment.application.data.student.cancel;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class CancelAssignmentsData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
