package com.process.sh4re.global.exception;

import com.process.sh4re.global.statuscode.StatusCode;

public class SubjectException extends ApplicationException {

    public SubjectException(StatusCode statusCode) {
        super(statusCode);
    }

    public SubjectException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public SubjectException(StatusCode statusCode, String message) {
        super(statusCode, message);
    }
}
