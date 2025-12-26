package com.process.sh4re.domain.notice.presentation.dto;

import lombok.Builder;

public class DownloadNoticeFileDto {

  @Builder
  public record Response(
      String url
  ) {}
}
