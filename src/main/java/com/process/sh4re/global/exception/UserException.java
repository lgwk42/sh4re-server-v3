package com.process.sh4re.global.exception;

import lombok.Getter;
import com.process.sh4re.global.statuscode.StatusCode;

@Getter
public class UserException extends ApplicationException {
    public UserException(StatusCode statusCode) {
        super(statusCode);
    }

    public UserException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public UserException(StatusCode statusCode, String message) {
        super(statusCode, message);
    }
}
