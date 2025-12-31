package com.process.sh4re.domain.notice.application.data;

import lombok.Builder;

public class DeleteNoticeData {
    @Builder
    public record Command(
        Long noticeId,
        Long userId
    ) {
    }

    @Builder
    public record Result(
        Long noticeId
    ) {
    }
}
