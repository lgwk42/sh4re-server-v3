package com.process.sh4re.domain.notice.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.notice.statuscode.NoticeStatusCode;

public class NoticeNotFoundException extends NotFoundException {
  public NoticeNotFoundException() {
    super(NoticeStatusCode.NOTICE_NOT_FOUND);
  }

  public NoticeNotFoundException(Throwable cause) {
    super(NoticeStatusCode.NOTICE_NOT_FOUND, cause);
  }
}
