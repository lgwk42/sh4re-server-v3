package com.process.sh4re.domain.code.dto;

import jakarta.validation.constraints.NotNull;

public record ToggleLikeResponse(
        @NotNull(message = "좋아요 유무의 정보는 필수 반환값입니다.")
        Boolean isLiked,
        @NotNull(message = "좋아요 수는 필수 반환값입니다.")
        Long likeCount
) {
}