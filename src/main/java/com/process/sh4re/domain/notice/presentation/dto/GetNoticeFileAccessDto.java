package com.process.sh4re.domain.notice.presentation.dto;

import lombok.Builder;

public class GetNoticeFileAccessDto {
    @Builder
    public record Response(
        String url
    ) {
    }
}
