package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.exception.BadRequestException;

public class WrongUserEmailFormatException extends BadRequestException {
    public WrongUserEmailFormatException() {
        super(AuthStatusCode.WRONG_USERNAME_FORMAT);
    }

    public WrongUserEmailFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_USERNAME_FORMAT, cause);
    }
}
