package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.ClassInfoStatusCode;

public class ClassInfoNotFoundException extends NotFoundException {
    public ClassInfoNotFoundException() {
        super(ClassInfoStatusCode.CLASS_INFO_NOT_FOUND);
    }

    public ClassInfoNotFoundException(Throwable cause) {
        super(ClassInfoStatusCode.CLASS_INFO_NOT_FOUND, cause);
    }
}
