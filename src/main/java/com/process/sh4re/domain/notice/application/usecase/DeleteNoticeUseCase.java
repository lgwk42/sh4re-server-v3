package com.process.sh4re.domain.notice.application.usecase;

import com.process.sh4re.domain.notice.application.data.DeleteNoticeData;
import com.process.sh4re.domain.notice.domain.entity.Notice;
import com.process.sh4re.domain.notice.exception.NoticeNotFoundException;
import com.process.sh4re.domain.notice.policy.NoticePolicy;
import com.process.sh4re.domain.notice.repository.NoticeRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class DeleteNoticeUseCase {
  private final NoticeRepository noticeRepository;
  private final NoticePolicy noticePolicy;
  private final UserRepository userRepository;

  public DeleteNoticeData.Result execute(DeleteNoticeData.Command command) {
    User user = userRepository.findById(command.userId()).orElseThrow(UserNotFoundException::new);
    Notice notice = noticeRepository.findById(command.noticeId()).orElseThrow(NoticeNotFoundException::new);

    noticePolicy.checkDelete(user, notice);
    noticeRepository.deleteById(command.noticeId());

    return new DeleteNoticeData.Result(command.noticeId());
  }
}
