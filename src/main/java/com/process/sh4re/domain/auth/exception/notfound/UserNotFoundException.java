package com.process.sh4re.domain.auth.exception.notfound;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
        super(AuthStatusCode.USER_NOT_FOUND);
    }

    public UserNotFoundException(Throwable cause) {
        super(AuthStatusCode.USER_NOT_FOUND, cause);
    }
}
