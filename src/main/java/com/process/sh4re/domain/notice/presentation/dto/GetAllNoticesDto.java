package com.process.sh4re.domain.notice.presentation.dto;

import com.process.sh4re.domain.notice.vo.AttachedFile;
import java.time.Instant;
import java.util.List;
import lombok.Builder;

public class GetAllNoticesDto {

  public record Response(
      List<NoticeResponse> notices
  ) {}

  @Builder
  public record NoticeResponse(
      Long id,
      String title,
      String author,
      List<AttachedFile> attachedFiles,
      Instant createdAt
  ) {}
}
