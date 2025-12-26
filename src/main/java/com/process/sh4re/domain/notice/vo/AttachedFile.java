package com.process.sh4re.domain.notice.vo;

import lombok.Builder;

@Builder
public record AttachedFile (
    Long id,
    String title,
    String url
) {}