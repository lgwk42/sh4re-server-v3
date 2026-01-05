package com.process.sh4re.domain.subject.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import lombok.Builder;

public class UpdateSubjectDto {
    @Builder
    public record Request(
            String name,
            String description,
            Integer year,
            Integer grade
    ) {
        public UpdateSubjectData.Command toCommand(Actor actor, Long subjectId) {
            return UpdateSubjectData.Command.builder()
                    .actor(actor)
                    .subjectId(subjectId)
                    .name(this.name())
                    .description(this.description())
                    .year(this.year())
                    .grade(this.grade())
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade
    ) {
    }
}
