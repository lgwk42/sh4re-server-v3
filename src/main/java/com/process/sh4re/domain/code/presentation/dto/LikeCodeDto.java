package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class LikeCodeDto {

    @Builder
    public record Response(
            Long id,
            @JsonProperty("is_liked")
            Boolean isLiked,
            @JsonProperty("like_count")
            Integer likeCount
    ) {}
}
