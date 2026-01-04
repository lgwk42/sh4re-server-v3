package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongNameFormatException extends BadRequestException {
    public WrongNameFormatException() {
        super(AuthStatusCode.WRONG_NAME_FORMAT);
    }

    public WrongNameFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_NAME_FORMAT, cause);
    }
}
