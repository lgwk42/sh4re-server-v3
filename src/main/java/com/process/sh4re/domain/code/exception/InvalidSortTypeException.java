package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.ApplicationException;

public class InvalidSortTypeException extends ApplicationException {
    public InvalidSortTypeException() {
        super(CodeStatusCode.INVALID_SORT_TYPE);
    }

    public InvalidSortTypeException(Throwable cause) {
        super(CodeStatusCode.INVALID_SORT_TYPE, cause);
    }
}
