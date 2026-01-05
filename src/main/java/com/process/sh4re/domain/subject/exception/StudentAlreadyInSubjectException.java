package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.ConflictException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class StudentAlreadyInSubjectException extends ConflictException {
    public StudentAlreadyInSubjectException() {
        super(SubjectStatusCode.STUDENT_ALREADY_IN_SUBJECT);
    }
}
