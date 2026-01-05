package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.UserAssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class UserAssignmentNotFoundException extends NotFoundException {
    public UserAssignmentNotFoundException() {
        super(UserAssignmentStatusCode.USER_ASSIGNMENT_NOT_FOUND);
    }

    public UserAssignmentNotFoundException(Throwable cause) {
        super(UserAssignmentStatusCode.USER_ASSIGNMENT_NOT_FOUND, cause);
    }
}
