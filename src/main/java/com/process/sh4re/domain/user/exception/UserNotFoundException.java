package com.process.sh4re.domain.user.exception;

import com.process.sh4re.domain.common.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.UserStatusCode;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
      super(UserStatusCode.DAEHYEON_4_GO);
      }

    public UserNotFoundException(Throwable cause) {
      super(UserStatusCode.DAEHYEON_4_GO, cause);
    }
}
