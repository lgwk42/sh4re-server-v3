package com.process.sh4re.domain.group.presentation.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.GetMyGroupsData;

public class GetMyGroupsDto {
    public record Request(
            Integer year,
            Integer grade
    ) {
        public GetMyGroupsData.Command toCommand(Actor actor) {
            return new GetMyGroupsData.Command(actor, year, grade);
        }
    }

    public record Response(
            List<GroupDto> groups
    ) {
        public static Response from(GetMyGroupsData.Result result) {
            return new Response(
                    result.groups().stream()
                            .map(g -> new GroupDto(
                                    g.id(), 
                                    g.name(), 
                                    g.subjectName(),
                                    g.year(), 
                                    g.grade(),
                                    g.createdAt(), 
                                    g.updatedAt()
                            ))
                            .collect(Collectors.toList())
            );
        }
    }

    public record GroupDto(
            Long id,
            String name,
            String subjectName,
            Integer year,
            Integer grade,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}
}
