package com.process.sh4re.domain.assignment.exception.forbidden;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class NotProperRoleException extends ForbiddenException {
    public NotProperRoleException() {
        super(AssignmentStatusCode.NOT_PROPER_ROLE);
    }

    public NotProperRoleException(Throwable cause) {
        super(AssignmentStatusCode.NOT_PROPER_ROLE, cause);
    }
}
