package com.process.sh4re.domain.subject.exception;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;

public class StudentNotFoundException extends NotFoundException {
    public StudentNotFoundException() {
        super(SubjectStatusCode.STUDENT_NOT_FOUND);
    }
}
