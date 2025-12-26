package com.process.sh4re.domain.notice.application.data;

import lombok.Builder;

public class DownloadNoticeFileData {

  @Builder
  public record Command(
      Long noticeId
  ) {}

  @Builder
  public record Result(
      String url
  ) {}
}
