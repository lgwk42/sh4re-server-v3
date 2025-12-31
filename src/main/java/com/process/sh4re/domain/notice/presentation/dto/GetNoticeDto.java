package com.process.sh4re.domain.notice.presentation.dto;

import java.time.Instant;
import java.util.List;

import com.process.sh4re.domain.notice.vo.AttachedFileVo;
import lombok.Builder;

public class GetNoticeDto {
    @Builder
    public record Response(
        Long id,
        String title,
        String content,
        String author,
        List<AttachedFileVo> attachedFiles,
        Instant createdAt
    ) {
    }
}
