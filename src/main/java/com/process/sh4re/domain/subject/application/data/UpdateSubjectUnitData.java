package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class UpdateSubjectUnitData {
    @Builder
    public record Command(
            Actor actor,
            String title,
            String description,
            Integer orderIndex
    ) {
    }

    @Builder
    public record Result(
            String title,
            String description,
            Integer orderIndex
    ) {
    }
}
