package com.process.sh4re.domain.subject.vo;

import lombok.Builder;

@Builder
public record TeacherVo(
    Long id,
    String name
) {}
