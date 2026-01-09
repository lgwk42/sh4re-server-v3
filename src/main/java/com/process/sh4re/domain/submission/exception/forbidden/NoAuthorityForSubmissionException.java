package com.process.sh4re.domain.submission.exception.forbidden;

import com.process.sh4re.domain.exception.exception.ForbiddenException;
import com.process.sh4re.domain.submission.statuscode.SubmissionStatusCode;

public class NoAuthorityForSubmissionException extends ForbiddenException {
    public NoAuthorityForSubmissionException() {
        super(SubmissionStatusCode.NO_AUTHORITY_FOR_SUBMISSION);
    }

    public NoAuthorityForSubmissionException(Throwable cause) {
        super(SubmissionStatusCode.NO_AUTHORITY_FOR_SUBMISSION, cause);
    }
}
