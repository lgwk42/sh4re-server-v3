package com.process.sh4re.domain.assignment.exception.notfound;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.NotFoundException;

public class MySubmissionNotFoundException extends NotFoundException {
    public MySubmissionNotFoundException() {
        super(AssignmentStatusCode.MY_SUBMISSION_NOT_FOUND);
    }

    public MySubmissionNotFoundException(Throwable cause) {
        super(AssignmentStatusCode.MY_SUBMISSION_NOT_FOUND, cause);
    }
}
