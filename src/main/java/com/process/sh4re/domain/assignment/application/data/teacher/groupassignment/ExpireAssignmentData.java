package com.process.sh4re.domain.assignment.application.data.teacher.groupassignment;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class ExpireAssignmentData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }
}
