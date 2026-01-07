package com.process.sh4re.domain.subject.vo;

import lombok.Builder;

@Builder
public record StudentVo(
    Long id,
    String name
) {}
