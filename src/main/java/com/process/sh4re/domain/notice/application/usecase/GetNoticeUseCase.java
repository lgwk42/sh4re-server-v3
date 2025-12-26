package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.GetNoticeData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetNoticeUseCase {

  private final NoticeRepository noticeRepository;

  public GetNoticeData.Result execute(GetNoticeData.Command command) {
    return null;
  }
}
