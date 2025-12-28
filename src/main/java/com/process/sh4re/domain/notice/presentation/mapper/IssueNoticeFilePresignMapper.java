package com.process.sh4re.domain.notice.presentation.mapper;

import com.process.sh4re.domain.notice.application.data.IssueNoticeFilePresignData;
import com.process.sh4re.domain.notice.presentation.dto.IssueNoticeFilePresignDto;
import org.springframework.stereotype.Component;

@Component
public class IssueNoticeFilePresignMapper {
    private IssueNoticeFilePresignMapper() {}

    public static IssueNoticeFilePresignDto.Response toResponse(IssueNoticeFilePresignData.Result result) {
        return IssueNoticeFilePresignDto.Response.builder()
            .uploadUrl(result.url())
            .build();
    }
}
