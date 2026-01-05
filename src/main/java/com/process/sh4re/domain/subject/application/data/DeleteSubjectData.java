package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class DeleteSubjectData {
    @Builder
    public record Command(
            Actor actor,
            Long subjectId
    ) {
        public static Command from(Actor actor, Long subjectId) {
            return Command.builder()
                    .actor(actor)
                    .subjectId(subjectId)
                    .build();
        }
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
