package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.UpdateNoticeData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class UpdateNoticeUseCase {

  private NoticeRepository noticeRepository;

  public UpdateNoticeData.Result execute(UpdateNoticeData.Command command) {
    return null;
  }
}
