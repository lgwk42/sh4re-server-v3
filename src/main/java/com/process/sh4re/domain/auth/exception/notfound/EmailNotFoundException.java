package com.process.sh4re.domain.auth.exception.notfound;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class EmailNotFoundException extends NotFoundException {
    public EmailNotFoundException() {
        super(AuthStatusCode.EMAIL_NOT_FOUND);
    }

    public EmailNotFoundException(Throwable cause) {
        super(AuthStatusCode.EMAIL_NOT_FOUND, cause);
    }
}
