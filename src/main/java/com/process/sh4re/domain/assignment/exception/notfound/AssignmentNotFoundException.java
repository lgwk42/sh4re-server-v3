package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class AssignmentNotFoundException extends NotFoundException {
    public AssignmentNotFoundException() {
        super(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
    }

    public AssignmentNotFoundException(Throwable cause) {
        super(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND, cause);
    }
}
