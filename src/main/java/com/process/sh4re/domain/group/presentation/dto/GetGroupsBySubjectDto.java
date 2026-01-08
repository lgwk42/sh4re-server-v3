package com.process.sh4re.domain.group.presentation.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.GetGroupsBySubjectData;

public class GetGroupsBySubjectDto {
    // Request는 Query param이나 Path Variable로 받으므로 DTO 필요 없음. 하지만 Command 변환용으로 사용 가능.
    public record Request(Long subjectId) {
        public GetGroupsBySubjectData.Command toCommand(Actor actor) {
            return new GetGroupsBySubjectData.Command(actor, subjectId);
        }
    }

    public record Response(
            List<GroupDto> groups
    ) {
        public static Response from(GetGroupsBySubjectData.Result result) {
            return new Response(
                    result.groups().stream()
                            .map(g -> new GroupDto(g.id(), g.name(), g.createdAt(), g.updatedAt()))
                            .collect(Collectors.toList())
            );
        }
    }

    public record GroupDto(
            Long id,
            String name,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}
}
