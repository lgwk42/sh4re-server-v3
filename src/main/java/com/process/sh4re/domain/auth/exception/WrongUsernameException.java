package com.process.sh4re.domain.auth.exception;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.exception.BadRequestException;

public class WrongUsernameException extends BadRequestException {
    public WrongUsernameException() {
        super(AuthStatusCode.WRONG_USERNAME);
    }

    public WrongUsernameException(Throwable cause) {
        super(AuthStatusCode.WRONG_USERNAME, cause);
    }
}
