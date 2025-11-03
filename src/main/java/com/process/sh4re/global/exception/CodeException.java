package com.process.sh4re.global.exception;

import com.process.sh4re.global.statuscode.StatusCode;

public class CodeException extends ApplicationException {
    public CodeException(StatusCode statusCode) {
        super(statusCode);
    }

    public static CodeException of(StatusCode statusCode) {
        return new CodeException(statusCode);
    }
}