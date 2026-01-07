package com.process.sh4re.domain.code.vo;

import lombok.Builder;

@Builder
public record AuthorVo(
    Long id,
    String name
) {}
