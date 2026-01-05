package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectNotFoundException extends NotFoundException {
    public SubjectNotFoundException() {
      super(SubjectStatusCode.SUBJECT_NOT_FOUND);
    }

    public SubjectNotFoundException(Throwable cause) {
      super(SubjectStatusCode.SUBJECT_NOT_FOUND, cause);
    }
}
