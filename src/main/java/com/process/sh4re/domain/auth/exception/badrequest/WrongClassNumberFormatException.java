package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongClassNumberFormatException extends BadRequestException {
    public WrongClassNumberFormatException() {
        super(AuthStatusCode.WRONG_CLASS_NUMBER_FORMAT);
    }

    public WrongClassNumberFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_CLASS_NUMBER_FORMAT, cause);
    }
}
