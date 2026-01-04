package com.process.sh4re.domain.subject.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

@Builder
public record SubjectVo(
    Long id,
    String name,
    String description,
    Integer year,
    Integer grade,
    @JsonProperty("created_at")
    String createdAt,
    TeacherVo teacher,
    List<StudentVo> students // TODO: unit도 줘야 하지 않을까?
) {}
