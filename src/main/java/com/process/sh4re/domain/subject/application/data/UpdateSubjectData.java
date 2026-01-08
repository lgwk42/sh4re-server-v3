package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class UpdateSubjectData {
    @Builder
    public record Command(
            Actor actor,
            Long subjectId,
            String name,
            String description
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String name,
            String description
    ) {
    }
}
