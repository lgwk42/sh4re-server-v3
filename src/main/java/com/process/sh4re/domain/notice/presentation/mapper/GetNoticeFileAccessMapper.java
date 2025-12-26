package com.process.sh4re.domain.notice.presentation.mapper;

import com.process.sh4re.domain.notice.application.data.DownloadNoticeFileData;
import com.process.sh4re.domain.notice.presentation.dto.DownloadNoticeFileDto;

public class DownloadNoticeFileMapper {

  private DownloadNoticeFileMapper() {}

  public static DownloadNoticeFileDto.Response toResponse(DownloadNoticeFileData.Result result) {
    return DownloadNoticeFileDto.Response.builder()
        .url(result.url())
        .build();
  }
}
