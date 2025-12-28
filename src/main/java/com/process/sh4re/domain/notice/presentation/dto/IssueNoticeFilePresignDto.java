package com.process.sh4re.domain.notice.presentation.dto;

import lombok.Builder;

public class IssueNoticeFilePresignDto {
    @Builder
    public record Response(
        String uploadUrl
    ) {
    }
}
