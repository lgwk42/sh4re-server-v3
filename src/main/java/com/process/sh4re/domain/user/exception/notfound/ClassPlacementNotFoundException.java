package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.ClassPlacementStatusCode;

public class ClassPlacementNotFoundException extends NotFoundException {
    public ClassPlacementNotFoundException() {
        super(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
    }

    public ClassPlacementNotFoundException(Throwable cause) {
        super(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND, cause);
    }
}
