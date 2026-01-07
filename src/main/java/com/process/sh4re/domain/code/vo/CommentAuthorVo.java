package com.process.sh4re.domain.code.vo;

import lombok.Builder;

@Builder
public record CommentAuthorVo(
    Long id,
    String name
) {}
