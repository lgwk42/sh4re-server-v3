package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.GroupAssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class GroupAssignmentNotFoundException extends NotFoundException {
    public GroupAssignmentNotFoundException() {
        super(GroupAssignmentStatusCode.GROUP_ASSIGNMENT_NOT_FOUND);
    }

    public GroupAssignmentNotFoundException(Throwable cause) {
        super(GroupAssignmentStatusCode.GROUP_ASSIGNMENT_NOT_FOUND, cause);
    }
}
