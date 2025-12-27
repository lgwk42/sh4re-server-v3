package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.GetAllNoticesData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetAllNoticesUseCase {

  private final NoticeRepository noticeRepository;

  public GetAllNoticesData.Result execute(GetAllNoticesData.Command command) {
    return null;
  }
}
