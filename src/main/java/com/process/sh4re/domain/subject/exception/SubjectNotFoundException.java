package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class SubjectNotFoundException extends NotFoundException {
    public SubjectNotFoundException() {
      super(SubjectStatusCode.DAEHYEON_4_GO);
      }

    public SubjectNotFoundException(Throwable cause) {
      super(SubjectStatusCode.DAEHYEON_4_GO, cause);
    }
}
