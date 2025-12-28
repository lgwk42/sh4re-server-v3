package com.process.sh4re.domain.auth.exception;

import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.error.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(AuthStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(AuthStatusCode.DAEHYEON_4_GO, cause);
    }
}
