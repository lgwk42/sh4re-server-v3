package com.process.sh4re.domain.notice.application.data;

import com.process.sh4re.domain.notice.vo.AttachedFile;
import com.process.sh4re.domain.notice.vo.NotAttachedFile;
import com.process.sh4re.domain.notice.vo.NoticeTarget;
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
      List<NotAttachedFile> attachedFile,
      List<NoticeTarget> targets
  ) {}

  @Builder
  public record Result(
      Long noticeId,
      Long authorId,
      String label,
      String title,
      String content,
      List<AttachedFile> attachedFile,
      List<NoticeTarget> target,
      Instant createdAt,
      Instant updatedAt
  ) {}
}
