package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class CreateSubjectUnitData {
    @Builder
    public record Command(
            Actor actor,
            String title,
            String description
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title,
            Integer orderIndex
    ) {
    }
}
