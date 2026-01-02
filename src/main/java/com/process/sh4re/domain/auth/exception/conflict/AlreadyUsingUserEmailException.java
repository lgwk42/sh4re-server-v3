package com.process.sh4re.domain.auth.exception.conflict;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.common.exception.ConflictException;

public class AlreadyUsingUserEmailException extends ConflictException {
    public AlreadyUsingUserEmailException() {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME);
    }

    public AlreadyUsingUserEmailException(Throwable cause) {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME, cause);
    }
}
