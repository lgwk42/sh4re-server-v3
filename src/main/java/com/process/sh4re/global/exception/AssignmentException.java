package com.process.sh4re.global.exception;

import com.process.sh4re.global.statuscode.StatusCode;

public class AssignmentException extends ApplicationException {

    public AssignmentException(StatusCode statusCode) {
        super(statusCode);
    }

    public AssignmentException(StatusCode statusCode, Throwable cause) {
        super(statusCode, cause);
    }

    public AssignmentException(StatusCode statusCode, String message) {
        super(statusCode, message);
    }

    public static AssignmentException of(StatusCode statusCode) {
        return new AssignmentException(statusCode);
    }

    public static AssignmentException of(StatusCode statusCode, Throwable cause) {
        return new AssignmentException(statusCode, cause);
    }

    public static AssignmentException of(StatusCode statusCode, String customMessage) {
        return new AssignmentException(statusCode, customMessage);
    }
}