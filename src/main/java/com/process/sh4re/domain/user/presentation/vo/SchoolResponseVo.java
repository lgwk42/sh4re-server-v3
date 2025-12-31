package com.process.sh4re.domain.user.presentation.vo;

import lombok.Builder;

@Builder
public record SchoolResponseVo(
    Long id,
    String name,
    String code
) {};