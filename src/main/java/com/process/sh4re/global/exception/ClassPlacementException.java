package com.process.sh4re.global.exception;

import lombok.Getter;
import com.process.sh4re.global.statuscode.StatusCode;

@Getter
public class ClassPlacementException extends ApplicationException {
    public ClassPlacementException(StatusCode statusCode) {
        super(statusCode);
    }

    public ClassPlacementException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public ClassPlacementException(StatusCode statusCode, String message) {
        super(statusCode, message);
    }
}
