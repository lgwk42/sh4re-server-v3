package com.process.sh4re.domain.notice.application.data;

import com.process.sh4re.domain.notice.vo.AttachedFile;
import java.time.Instant;
import java.util.List;
import lombok.Builder;

public class GetAllNoticesData {

  @Builder
  public record Command (
      Long subjectId
  ) {}

  public record Result (
      List<NoticeResult> notices
  ) {}

  @Builder
  public record NoticeResult(
      Long id,
      String label,
      String title,
      String content,
      String author,
      List<AttachedFile> attachedFiles,
      Instant createdAt,
      Instant updatedAt
  ) {}
}
