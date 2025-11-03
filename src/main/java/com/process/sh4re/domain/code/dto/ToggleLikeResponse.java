package com.process.sh4re.domain.code.dto;

public record ToggleLikeResponse(
        boolean isLiked,
        Long likeCount
) {
}