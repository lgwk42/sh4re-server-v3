package com.process.sh4re.domain.handout.vo;

import lombok.Builder;

@Builder
public record AttachedFileVo(
    Long id,
    String title,
    String filename,
    String contentType,
    Long size,
    String accessUrl
) {}
