package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.exception.BadRequestException;

public class WrongUserPasswordFormatException extends BadRequestException {
    public WrongUserPasswordFormatException() {
        super(AuthStatusCode.WRONG_USER_PASSWORD);
    }

    public WrongUserPasswordFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_USER_PASSWORD, cause);
    }
}
