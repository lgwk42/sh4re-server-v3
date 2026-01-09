package com.process.sh4re.domain.subject.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record SubjectVo(
    Long id,
    String name,
    String description,
    @JsonProperty("created_at")
    String createdAt,
    TeacherVo teacher
) {}
