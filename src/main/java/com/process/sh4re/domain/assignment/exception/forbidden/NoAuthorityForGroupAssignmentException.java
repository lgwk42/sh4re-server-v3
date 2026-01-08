package com.process.sh4re.domain.assignment.exception.forbidden;

import com.process.sh4re.domain.assignment.statuscode.GroupAssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.ForbiddenException;

public class NoAuthorityForGroupAssignmentException extends ForbiddenException {
    public NoAuthorityForGroupAssignmentException() {
        super(GroupAssignmentStatusCode.NO_AUTHORITY_FOR_GROUP_ASSIGNMENT);
    }

    public NoAuthorityForGroupAssignmentException(Throwable cause) {
        super(GroupAssignmentStatusCode.NO_AUTHORITY_FOR_GROUP_ASSIGNMENT, cause);
    }
}
