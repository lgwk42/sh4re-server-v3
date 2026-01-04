package com.process.sh4re.domain.auth.exception.badrequest;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongStudentNumberFormatException extends BadRequestException {
    public WrongStudentNumberFormatException() {
        super(AuthStatusCode.WRONG_STUDENT_NUMBER_FORMAT);
    }

    public WrongStudentNumberFormatException(Throwable cause) {
        super(AuthStatusCode.WRONG_STUDENT_NUMBER_FORMAT, cause);
    }
}
