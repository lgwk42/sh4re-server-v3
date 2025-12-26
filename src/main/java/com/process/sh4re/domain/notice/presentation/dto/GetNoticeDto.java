package com.process.sh4re.domain.notice.presentation.dto;

import com.process.sh4re.domain.notice.vo.AttachedFile;
import java.time.Instant;
import java.util.List;
import lombok.Builder;

public class GetNoticeDto {

  @Builder
  public record Response(
      Long id,
      String title,
      String content,
      String author,
      List<AttachedFile> attachedFiles,
      Instant createdAt
  ) {}
}
