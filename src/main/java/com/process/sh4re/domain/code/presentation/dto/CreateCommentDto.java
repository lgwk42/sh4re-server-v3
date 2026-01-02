package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.CreateCommentData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateCommentDto {
    @Builder
    public record Request(
            @NotNull(message = "코드 ID는 필수 입력값입니다.")
            @JsonProperty("code_id")
            Long codeId,
            @NotBlank(message = "내용은 필수 입력값입니다.")
            String content
    ) {
        public CreateCommentData.Command toCommand(Actor actor) {
            return CreateCommentData.Command.builder()
                    .actor(actor)
                    .codeId(this.codeId)
                    .content(this.content)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String content
    ) {}
}
