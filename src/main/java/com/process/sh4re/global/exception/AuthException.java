package com.process.sh4re.global.exception;

import lombok.Getter;
import com.process.sh4re.global.statuscode.StatusCode;

@Getter
public class AuthException extends ApplicationException {
    public AuthException(StatusCode statusCode) {
        super(statusCode);
    }

    public AuthException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public AuthException(StatusCode statusCode, String message) {
        super(statusCode, message);
    }
}
