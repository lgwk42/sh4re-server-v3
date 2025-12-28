package com.process.sh4re.global.error.exception;

import com.process.sh4re.global.error.statuscode.StatusCode;
import org.springframework.http.HttpStatus;

public abstract class UnAuthorizedException extends ApplicationException {
    protected UnAuthorizedException(StatusCode statusCode) {
        super(statusCode);
    }

    protected UnAuthorizedException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
