package com.process.sh4re.domain.school.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.school.statuscode.SchoolStatusCode;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(SchoolStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(SchoolStatusCode.DAEHYEON_4_GO, cause);
    }
}
