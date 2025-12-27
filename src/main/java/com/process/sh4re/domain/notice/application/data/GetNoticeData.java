package com.process.sh4re.domain.notice.application.data;

import com.process.sh4re.domain.notice.vo.AttachedFile;
import java.time.Instant;
import java.util.List;
import lombok.Builder;

public class GetNoticeData {

  @Builder
  public record Command (
      Long id
  ) {}

  @Builder
  public record Result(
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
