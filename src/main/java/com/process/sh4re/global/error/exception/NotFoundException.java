package com.process.sh4re.global.error.exception;

import com.process.sh4re.global.error.statuscode.StatusCode;
import org.springframework.http.HttpStatus;

public abstract class NotFoundException extends ApplicationException {
    protected NotFoundException(StatusCode statusCode) {
        super(statusCode);
    }

    protected NotFoundException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
