package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.ForbiddenException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectAccessDeniedException extends ForbiddenException {
    public SubjectAccessDeniedException() {
        super(SubjectStatusCode.SUBJECT_ACCESS_DENIED);
    }

    public SubjectAccessDeniedException(Throwable cause) {
        super(SubjectStatusCode.SUBJECT_ACCESS_DENIED, cause);
    }
}
