package com.process.sh4re.domain.exception.exception;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import org.springframework.http.HttpStatus;

public abstract class ConflictException extends ApplicationException {
    protected ConflictException(StatusCode statusCode) {
        super(statusCode);
    }

    protected ConflictException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.CONFLICT;
    }
}
