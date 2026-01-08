package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;

import java.time.LocalDateTime;
import java.util.List;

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
