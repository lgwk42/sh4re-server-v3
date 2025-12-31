package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;
import com.process.sh4re.global.error.exception.NotFoundException;

public class SubjectNotFoundException extends NotFoundException {
    public SubjectNotFoundException() {
      super(SubjectStatusCode.DAEHYEON_4_GO);
      }

    public SubjectNotFoundException(Throwable cause) {
      super(SubjectStatusCode.DAEHYEON_4_GO, cause);
    }
}
