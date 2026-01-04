package com.process.sh4re.domain.assignment.exception;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(AssignmentStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(AssignmentStatusCode.DAEHYEON_4_GO, cause);
    }
}
