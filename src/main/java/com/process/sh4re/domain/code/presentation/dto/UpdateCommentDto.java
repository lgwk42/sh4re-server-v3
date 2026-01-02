package com.process.sh4re.domain.code.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.UpdateCommentData;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

public class UpdateCommentDto {
    @Builder
    public record Request(
            @NotBlank(message = "내용은 필수 입력값입니다.")
            String content
    ) {
        public UpdateCommentData.Command toCommand(Actor actor, Long commentId) {
            return UpdateCommentData.Command.builder()
                    .actor(actor)
                    .commentId(commentId)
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
