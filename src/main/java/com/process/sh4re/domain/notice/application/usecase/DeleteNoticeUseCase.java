package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.DeleteNoticeData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class DeleteNoticeUseCase {

  private final NoticeRepository noticeRepository;

  public DeleteNoticeData.Result execute(DeleteNoticeData.Command command) {
    return null;
  }
}
