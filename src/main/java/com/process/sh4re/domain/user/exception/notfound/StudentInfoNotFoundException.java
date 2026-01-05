package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.ClassInfoStatusCode;
import com.process.sh4re.domain.user.statuscode.StudentInfoStatusCode;

public class StudentInfoNotFoundException extends NotFoundException {
    public StudentInfoNotFoundException() {
        super(StudentInfoStatusCode.STUDENT_INFO_NOT_FOUND);
    }

    public StudentInfoNotFoundException(Throwable cause) {
        super(StudentInfoStatusCode.STUDENT_INFO_NOT_FOUND, cause);
    }
}
