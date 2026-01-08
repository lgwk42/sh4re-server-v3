package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;

public class CreateGroupData {
    public record Command(
            Actor actor,
            Long subjectId,
            String name,
            Integer year,
            Integer grade
    ) {}

    public record Result(
            Long id
    ) {}
}
