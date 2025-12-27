package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class CreateCommentData {

    @Builder
    public record CreateCommentCommand(
            Long codeId,
            String content
    ) {
    }

    @Builder
    public record CreateCommentResult(
            Long id,
            String content
    ) {

    }
}
