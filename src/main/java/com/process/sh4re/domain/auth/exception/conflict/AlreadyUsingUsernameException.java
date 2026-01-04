package com.process.sh4re.domain.auth.exception.conflict;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.ConflictException;

public class AlreadyUsingUsernameException extends ConflictException {
    public AlreadyUsingUsernameException() {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME);
    }

    public AlreadyUsingUsernameException(Throwable cause) {
        super(AuthStatusCode.ALREADY_EXISTS_USERNAME, cause);
    }
}
