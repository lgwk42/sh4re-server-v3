package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;

import java.util.List;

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
