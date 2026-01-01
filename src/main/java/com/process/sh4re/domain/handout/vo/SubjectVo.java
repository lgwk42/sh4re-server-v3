package com.process.sh4re.domain.handout.vo;

import lombok.Builder;

@Builder
public record SubjectVo(
    Long id,
    String name,
    Integer grade,
    Integer classNumber
) {}
