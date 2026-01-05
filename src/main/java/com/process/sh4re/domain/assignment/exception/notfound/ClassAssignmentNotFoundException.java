package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.ClassAssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class ClassAssignmentNotFoundException extends NotFoundException {
    public ClassAssignmentNotFoundException() {
        super(ClassAssignmentStatusCode.CLASS_ASSIGNMENT_NOT_FOUND);
    }

    public ClassAssignmentNotFoundException(Throwable cause) {
        super(ClassAssignmentStatusCode.CLASS_ASSIGNMENT_NOT_FOUND, cause);
    }
}
