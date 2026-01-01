package com.process.sh4re.domain.notice.policy;

import com.process.sh4re.domain.notice.domain.entity.Notice;
import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

@Component
public class NoticePolicy {

  public void checkDelete(User user, Notice notice) {
    if(user.isAdmin()) return;
    if(notice.isAuthor(user.getUserId())) return;

    throw new AccessDeniedException("공지 삭제 권한 없음");
  }
}
