package com.process.sh4re.domain.handout.vo;

import lombok.Builder;

import java.util.List;

@Builder
public record HandoutVo(
    Long id,
    String title,
    String description,
    Integer orderIndex,
    List<AttachedFileVo> attachedFiles
) {}
