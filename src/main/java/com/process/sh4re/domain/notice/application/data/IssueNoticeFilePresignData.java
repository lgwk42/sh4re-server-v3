package com.process.sh4re.domain.notice.application.data;

import lombok.Builder;

public class IssueNoticeFilePresignData {
    @Builder
    public record Command(
       Long userId
    ) {
    }

    @Builder
    public record Result(
        String url
    ) {
    }
}
