package com.process.sh4re.domain.assignment.exception.badrequest;

import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.domain.exception.exception.BadRequestException;

public class WrongFileSizeException extends BadRequestException {
    public WrongFileSizeException() {
        super(AssignmentStatusCode.WRONG_FILE_SIZE);
    }

    public WrongFileSizeException(Throwable cause) {
        super(AssignmentStatusCode.WRONG_FILE_SIZE, cause);
    }
}
