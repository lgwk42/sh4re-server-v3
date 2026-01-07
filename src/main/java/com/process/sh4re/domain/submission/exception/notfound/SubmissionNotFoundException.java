package com.process.sh4re.domain.submission.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.submission.statuscode.SubmissionStatusCode;

public class SubmissionNotFoundException extends NotFoundException {
    public SubmissionNotFoundException() {
        super(SubmissionStatusCode.SUBMISSION_NOT_FOUND);
    }

    public SubmissionNotFoundException(Throwable cause) {
        super(SubmissionStatusCode.SUBMISSION_NOT_FOUND, cause);
    }
}
