package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class DeleteCommentData {

    @Builder
    public record DeleteCommentCommand(
            Long id
    ) {
        public static DeleteCommentData.DeleteCommentCommand from(Long codeId) {
            return new DeleteCommentData.DeleteCommentCommand(codeId);
        }
    }

    @Builder
    public record DeleteCommentResult(
            Long id
    ) {}
}
