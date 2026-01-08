package com.process.sh4re.domain.group.application.data;

import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;

public class RemoveStudentsFromGroupData {
    public record Command(
            Actor actor,
            List<Long> studentIds
    ) {}

    public record Result(
            Long groupId,
            int removedCount
    ) {}
}
