package com.process.sh4re.domain.handout.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.handout.statuscode.HandoutStatusCode;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(HandoutStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(HandoutStatusCode.DAEHYEON_4_GO, cause);
    }
}
