package com.process.sh4re.domain.group.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.CreateGroupData;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateGroupDto {
    public record Request(
            @NotBlank(message = "그룹 이름은 필수입니다.")
            String name,
            @NotNull(message = "년도는 필수입니다.")
            Integer year,
            @NotNull(message = "학년은 필수입니다.")
            Integer grade
    ) {
        public CreateGroupData.Command toCommand(Actor actor, Long subjectId) {
            return new CreateGroupData.Command(actor, subjectId, name, year, grade);
        }
    }

    public record Response(
            Long id
    ) {
        public static Response from(CreateGroupData.Result result) {
            return new Response(result.id());
        }
    }
}
