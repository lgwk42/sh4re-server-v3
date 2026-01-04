package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class CodeNotFoundException extends NotFoundException {
    public CodeNotFoundException() {
        super(CodeStatusCode.CODE_NOT_FOUND);
    }

    public CodeNotFoundException(Throwable cause) {
        super(CodeStatusCode.CODE_NOT_FOUND, cause);
    }
}
