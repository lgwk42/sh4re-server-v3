package com.process.sh4re.domain.user.exception.notfound;

import com.process.sh4re.domain.exception.exception.NotFoundException;
import com.process.sh4re.domain.user.statuscode.StudentInfoStatusCode;

public class UserInfoNotFoundException extends NotFoundException {
    public UserInfoNotFoundException() {
        super(StudentInfoStatusCode.STUDENT_INFO_NOT_FOUND);
    }

    public UserInfoNotFoundException(Throwable cause) {
        super(StudentInfoStatusCode.STUDENT_INFO_NOT_FOUND, cause);
    }
}
