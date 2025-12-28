package com.process.sh4re.domain.notice.presentation.mapper;

import com.process.sh4re.domain.notice.application.data.GetAllNoticesData;
import com.process.sh4re.domain.notice.presentation.dto.GetAllNoticesDto;
import com.process.sh4re.domain.notice.presentation.dto.GetAllNoticesDto.NoticeResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllNoticesDtoMapper {
    private GetAllNoticesDtoMapper() {}

    public static GetAllNoticesDto.Response toResponse(GetAllNoticesData.Result result) {
        List<NoticeResponse> noticeResponses = result.notices().stream()
            .map(notice ->
                NoticeResponse.builder()
                    .id(notice.id())
                    .title(notice.title())
                    .author(notice.author())
                    .attachedFiles(notice.attachedFiles())
                    .createdAt(notice.createdAt())
                    .build()
            ).toList();

        return new GetAllNoticesDto.Response(noticeResponses);
    }
}
