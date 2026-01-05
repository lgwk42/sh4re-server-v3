package com.process.sh4re.domain.subject.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record StudentVo(
    Long id,
    String name,
    @JsonProperty("profile_url")
    String profileUrl
) {}
