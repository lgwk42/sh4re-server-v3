package com.process.sh4re.domain.code.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record CommentAuthorVo(
    Long id,
    String name,
    @JsonProperty("profile_url")
    String profileUrl
) {}
