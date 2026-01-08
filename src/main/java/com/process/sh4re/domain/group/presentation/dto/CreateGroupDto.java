package com.process.sh4re.domain.group.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.CreateGroupData;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateGroupDto {
    public record Request(
            @NotNull(message = "과목 ID는 필수입니다.")
            Long subjectId,
            @NotBlank(message = "그룹 이름은 필수입니다.")
            String name
    ) {
        public CreateGroupData.Command toCommand(Actor actor) {
            return new CreateGroupData.Command(actor, subjectId, name);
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
