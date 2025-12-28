package com.process.sh4re.domain.notice.application.data;

import com.process.sh4re.domain.notice.vo.AttachedFileVo;
import com.process.sh4re.domain.notice.vo.NotAttachedFileVo;
import com.process.sh4re.domain.notice.vo.NoticeTargetVo;
import java.time.Instant;
import java.util.List;
import lombok.Builder;

public class UpdateNoticeData {
    @Builder
    public record Command(
        Long noticeId,
        Long userId,
        String label,
        String title,
        String content,
        List<NotAttachedFileVo> attachedFile,
        List<NoticeTargetVo> targets
    ) {
    }

    @Builder
    public record Result(
        Long noticeId,
        Long authorId,
        String label,
        String title,
        String content,
        List<AttachedFileVo> attachedFile,
        List<NoticeTargetVo> target,
        Instant createdAt,
        Instant updatedAt
    ) {
    }
}
