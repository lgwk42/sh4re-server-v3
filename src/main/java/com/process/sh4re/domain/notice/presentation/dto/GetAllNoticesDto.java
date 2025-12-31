package com.process.sh4re.domain.notice.presentation.dto;

import java.time.Instant;
import java.util.List;

import com.process.sh4re.domain.notice.vo.AttachedFileVo;
import lombok.Builder;

public class GetAllNoticesDto {
    public record Response(
        List<NoticeResponse> notices
    ) {
    }

    @Builder
    public record NoticeResponse(
        Long id,
        String title,
        String author,
        List<AttachedFileVo> attachedFiles,
        Instant createdAt
    ) {
    }
}
