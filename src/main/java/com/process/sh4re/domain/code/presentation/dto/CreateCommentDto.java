package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.code.application.data.CreateCommentData;
import lombok.Builder;

public class CreateCommentDto {

    @Builder
    public record Request(
            @JsonProperty("code_id")
            Long codeId,
            String content
    ) {
        public CreateCommentData.CreateCommentCommand toCommand() {
            return CreateCommentData.CreateCommentCommand.builder()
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
