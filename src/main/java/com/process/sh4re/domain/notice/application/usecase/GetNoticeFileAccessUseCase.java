package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.GetNoticeFileAccessData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetNoticeFileAccessUseCase {

  private NoticeRepository noticeRepository;

  public GetNoticeFileAccessData.Result execute(GetNoticeFileAccessData.Command command) {
    return null;
  }
}
