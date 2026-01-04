package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class CodeAccessForbiddenException extends ForbiddenException {
    public CodeAccessForbiddenException() {
        super(CodeStatusCode.CODE_ACCESS_FORBIDDEN);
    }

    public CodeAccessForbiddenException(Throwable cause) {
        super(CodeStatusCode.CODE_ACCESS_FORBIDDEN, cause);
    }
}
