package com.process.sh4re.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatusCode;

@Getter
public class ApplicationException extends RuntimeException {
    private HttpStatusCode httpStatusCode;

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(HttpStatusCode statusCode) {
        super(statusCode.toString());
        this.httpStatusCode = statusCode;
    }

    public ApplicationException(String message, HttpStatusCode statusCode) {
        super(message);
        this.httpStatusCode = statusCode;
    }

    public ApplicationException(HttpStatusCode statusCode, Throwable cause) {
        super(cause);
        this.httpStatusCode = statusCode;
    }

    public static ApplicationException of(HttpStatusCode statusCode) {
        return new ApplicationException(statusCode);
    }

    public static ApplicationException of(HttpStatusCode statusCode, String message) {
        return new ApplicationException(message, statusCode);
    }

    public static ApplicationException of(HttpStatusCode statusCode, Throwable cause) {
        return new ApplicationException(statusCode, cause);
    }
}
