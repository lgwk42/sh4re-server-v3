package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.CreateNoticeData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class CreateNoticeUseCase {
  private final NoticeRepository noticeRepository;

  public CreateNoticeData.Result execute(CreateNoticeData.Command command) {
    return null;
  }
}
