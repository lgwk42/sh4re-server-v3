package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class InvalidLanguageTypeException extends BadRequestException {
    public InvalidLanguageTypeException() {
        super(CodeStatusCode.INVALID_LANGUAGE_TYPE);
    }

    public InvalidLanguageTypeException(Throwable cause) {
        super(CodeStatusCode.INVALID_LANGUAGE_TYPE, cause);
    }
}
