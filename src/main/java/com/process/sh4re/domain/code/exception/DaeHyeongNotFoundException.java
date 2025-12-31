package com.process.sh4re.domain.code.exception;

import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.domain.common.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(CodeStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(CodeStatusCode.DAEHYEON_4_GO, cause);
    }
}
