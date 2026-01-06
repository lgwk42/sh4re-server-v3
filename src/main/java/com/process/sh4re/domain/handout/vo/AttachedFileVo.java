package com.process.sh4re.domain.handout.vo;

import lombok.Builder;

@Builder
public record AttachedFileVo(
    Long id,
    String filename,  // 원본 파일명 (HandoutFile.filename과 동일)
    String contentType,
    Long size,
    String accessUrl
) {}
