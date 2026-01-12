package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;

public class DeleteGroupData {
    public record Command(
            Actor actor,
            Long groupId
    ) {}

    public record Result(
            Long id,
            boolean hasStudents
    ) {}
}
