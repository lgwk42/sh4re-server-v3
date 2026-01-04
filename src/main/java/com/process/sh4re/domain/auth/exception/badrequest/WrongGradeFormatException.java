package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongGradeFormatException extends BadRequestException {
    public WrongGradeFormatException() {
        super(AuthStatusCode.WRONG_GRADE_FORMAT);
    }

    public WrongGradeFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_GRADE_FORMAT, cause);
    }
}
