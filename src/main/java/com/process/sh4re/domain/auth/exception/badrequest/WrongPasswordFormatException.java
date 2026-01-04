package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongPasswordFormatException extends BadRequestException {
    public WrongPasswordFormatException() {
        super(AuthStatusCode.WRONG_PASSWORD_FORMAT);
    }

    public WrongPasswordFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_PASSWORD_FORMAT, cause);
    }
}
