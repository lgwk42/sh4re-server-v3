package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.ForbiddenException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectCreatePermissionDeniedException extends com.process.sh4re.domain.exception.exception.ForbiddenException {
    public SubjectCreatePermissionDeniedException() {
        super(SubjectStatusCode.SUBJECT_CREATE_PERMISSION_DENIED);
    }

    public SubjectCreatePermissionDeniedException(Throwable cause) {
        super(SubjectStatusCode.SUBJECT_CREATE_PERMISSION_DENIED, cause);
    }
}
