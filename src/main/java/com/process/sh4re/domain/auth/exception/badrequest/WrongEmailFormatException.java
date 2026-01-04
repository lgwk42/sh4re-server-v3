package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongEmailFormatException extends BadRequestException {
    public WrongEmailFormatException() {
        super(AuthStatusCode.WRONG_EMAIL_FORMAT);
    }

    public WrongEmailFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_EMAIL_FORMAT, cause);
    }
}
