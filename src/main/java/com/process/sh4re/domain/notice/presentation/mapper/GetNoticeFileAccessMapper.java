package com.process.sh4re.domain.notice.presentation.mapper;

import com.process.sh4re.domain.notice.application.data.GetNoticeFileAccessData;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeFileAccessDto;
import org.springframework.stereotype.Component;

@Component
public class GetNoticeFileAccessMapper {
    private GetNoticeFileAccessMapper() {}

    public static GetNoticeFileAccessDto.Response toResponse(GetNoticeFileAccessData.Result result) {
        return GetNoticeFileAccessDto.Response.builder()
            .url(result.url())
            .build();
    }
}
