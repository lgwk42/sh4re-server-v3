package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;

import java.time.LocalDateTime;
import java.util.List;

public class GetMyGroupsData {
    public record Command(
            Actor actor,
            Integer year,
            Integer grade
    ) {}

    public record Result(
            List<GroupInfo> groups
    ) {}

    public record GroupInfo(
            Long id,
            String name,
            String subjectName,
            Integer year,
            Integer grade,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}
}
