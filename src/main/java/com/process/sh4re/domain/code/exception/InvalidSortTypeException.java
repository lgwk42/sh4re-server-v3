package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class InvalidSortTypeException extends BadRequestException {
    public InvalidSortTypeException() {
        super(CodeStatusCode.INVALID_SORT_TYPE);
    }

    public InvalidSortTypeException(Throwable cause) {
        super(CodeStatusCode.INVALID_SORT_TYPE, cause);
    }
}
