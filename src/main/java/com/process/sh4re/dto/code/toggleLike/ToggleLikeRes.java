package com.process.sh4re.dto.code.toggleLike;

public record ToggleLikeRes(
    boolean isLiked,
    Long likeCount
) {
}