package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.IssueNoticeFilePresignData;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class IssueNoticeFilePresignUseCase {

  private final NoticeRepository noticeRepository;

  public IssueNoticeFilePresignData.Result execute(IssueNoticeFilePresignData.Command command) {
    return null;
  }
}
