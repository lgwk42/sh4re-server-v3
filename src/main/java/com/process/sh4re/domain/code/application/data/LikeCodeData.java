package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

public class LikeCodeData {

    @Builder
    public record LikeCodeCommand(
            Long codeId
    ) {
        public static LikeCodeCommand from(Long codeId) {
            return new LikeCodeCommand(codeId);
        }
    }

    @Builder
    public record LikeCodeResult(
            Long id,
            Boolean isLiked,
            Integer likeCount
    ) {
    }

}
