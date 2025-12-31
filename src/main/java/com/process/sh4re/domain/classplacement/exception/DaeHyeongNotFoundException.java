package com.process.sh4re.domain.classplacement.exception;

import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
import com.process.sh4re.domain.common.exception.NotFoundException;

public class DaeHyeongNotFoundException extends NotFoundException {
    public DaeHyeongNotFoundException() {
        super(ClassPlacementStatusCode.DAEHYEON_4_GO);
    }

    public DaeHyeongNotFoundException(Throwable cause) {
        super(ClassPlacementStatusCode.DAEHYEON_4_GO, cause);
    }
}
