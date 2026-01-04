package com.process.sh4re.domain.exception.exception;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import org.springframework.http.HttpStatus;

public abstract class InternalServerException extends ApplicationException {
    protected InternalServerException(StatusCode statusCode) {
        super(statusCode);
    }

    protected InternalServerException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
