package com.process.sh4re.domain.exception.exception;

import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class ApplicationException extends RuntimeException {

    private final StatusCode statusCode;

    protected ApplicationException(StatusCode statusCode) {
        super(statusCode.getMessage());
        this.statusCode = statusCode;
    }

    protected ApplicationException(StatusCode statusCode, Throwable cause) {
        super(statusCode.getMessage(), cause);
        this.statusCode = statusCode;
    }

    public abstract HttpStatus getHttpStatus();
}
