package com.process.sh4re.domain.group.application.data;

import java.time.LocalDateTime;
import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;

public class GetGroupsBySubjectData {
    public record Command(
        Actor actor,
        Long subjectId
    ) {}

    public record Result(
        List<GroupInfo> groups
    ) {}

    public record GroupInfo(
        Long id,
        String name,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {}
}
