package com.process.sh4re.domain.code.dto;

public record ToggleLikeRes(
    boolean isLiked,
    Long likeCount
) {
}