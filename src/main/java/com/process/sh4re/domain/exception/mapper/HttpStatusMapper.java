package com.process.sh4re.domain.exception.mapper;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import org.springframework.http.HttpStatus;

// GlobalExceptionHandler에서 이용할 것이지만 SRP를 위해 구분
public final class HttpStatusMapper {

    private HttpStatusMapper() {

    }

    public static HttpStatus toHttpStatus(StatusCode statusCode) {
        ErrorCategory category = statusCode.getErrorCategory();

        return switch (category) {
            case BAD_REQUEST -> HttpStatus.BAD_REQUEST;
            case UNAUTHORIZED -> HttpStatus.UNAUTHORIZED;
            case FORBIDDEN -> HttpStatus.FORBIDDEN;
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case CONFLICT -> HttpStatus.CONFLICT;
            case INTERNAL_ERROR -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }
}
