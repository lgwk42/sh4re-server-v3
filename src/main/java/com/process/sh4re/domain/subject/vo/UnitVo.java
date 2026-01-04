package com.process.sh4re.domain.subject.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record UnitVo(
    Long id,
    String title,
    String description,
    @JsonProperty("order_index")
    Integer orderIndex
) {}
