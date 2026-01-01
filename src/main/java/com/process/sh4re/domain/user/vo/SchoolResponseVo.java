package com.process.sh4re.domain.user.vo;

import lombok.Builder;

@Builder
public record SchoolResponseVo(
    Long id,
    String name,
    String code
) {};