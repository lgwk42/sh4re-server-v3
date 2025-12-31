package com.process.sh4re.domain.notice.presentation.mapper;

import com.process.sh4re.domain.notice.application.data.GetNoticeData;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeDto;
import org.springframework.stereotype.Component;

@Component
public class GetNoticeDtoMapper {
    private GetNoticeDtoMapper() {}

    public static GetNoticeDto.Response toResponse(GetNoticeData.Result result) {
        return GetNoticeDto.Response.builder()
            .id(result.id())
            .title(result.title())
            .content(result.content())
            .author(result.author())
            .attachedFiles(result.attachedFiles())
            .createdAt(result.createdAt())
            .build();
    }
}
