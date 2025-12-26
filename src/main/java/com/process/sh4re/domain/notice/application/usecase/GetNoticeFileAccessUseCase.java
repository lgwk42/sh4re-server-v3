package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.DownloadNoticeFileData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class DownloadNoticeFileUseCase {

  private NoticeRepository noticeRepository;

  public DownloadNoticeFileData.Result execute(DownloadNoticeFileData.Command command) {
    return null;
  }
}
