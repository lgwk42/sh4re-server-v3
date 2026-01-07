package com.process.sh4re.domain.assignment.exception.forbidden;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class NoAuthorityForAssignmentException extends ForbiddenException {
    public NoAuthorityForAssignmentException() {
        super(AssignmentStatusCode.NO_AUTHORITY_FOR_ASSIGNMENT);
    }

    public NoAuthorityForAssignmentException(Throwable cause) {
        super(AssignmentStatusCode.NO_AUTHORITY_FOR_ASSIGNMENT, cause);
    }
}
