package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.UserStatusCode;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
          super(UserStatusCode.USER_NOT_FOUND);
    }

    public UserNotFoundException(Throwable cause) {
        super(UserStatusCode.USER_NOT_FOUND, cause);
    }
}
