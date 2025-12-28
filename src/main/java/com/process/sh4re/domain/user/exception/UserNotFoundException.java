package com.process.sh4re.domain.user.exception;

import com.process.sh4re.domain.user.statuscode.UserStatusCode;
import com.process.sh4re.global.error.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
      super(UserStatusCode.DAEHYEON_4_GO);
      }

    public UserNotFoundException(Throwable cause) {
      super(UserStatusCode.DAEHYEON_4_GO, cause);
    }
}
