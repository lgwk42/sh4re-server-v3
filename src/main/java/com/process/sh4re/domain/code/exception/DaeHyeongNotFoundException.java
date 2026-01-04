package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(CodeStatusCode.CODE_NOT_FOUND);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(CodeStatusCode.CODE_NOT_FOUND, cause);
    }
}
