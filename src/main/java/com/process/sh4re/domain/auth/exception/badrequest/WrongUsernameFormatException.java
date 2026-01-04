package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongUsernameFormatException extends BadRequestException {
    public WrongUsernameFormatException() {
        super(AuthStatusCode.WRONG_USERNAME_FORMAT);
    }

    public WrongUsernameFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_USERNAME_FORMAT, cause);
    }
}
