package com.process.sh4re.domain.notice.application.data;

import lombok.Builder;

public class GetNoticeFileAccessData {
    @Builder
    public record Command(
        Long userId,
        Long noticeId
    ) {
    }

    @Builder
    public record Result(
        String url
    ) {
    }
}
