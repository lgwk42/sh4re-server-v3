package com.process.sh4re.domain.auth.exception.conflict;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.ConflictException;

public class AlreadyUsingEmailException extends ConflictException {
    public AlreadyUsingEmailException() {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME);
    }

    public AlreadyUsingEmailException(Throwable cause) {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME, cause);
    }
}
