package com.process.sh4re.domain.exception.handler;

import com.process.sh4re.global.exception.dto.ErrorResponse;
import com.process.sh4re.global.exception.exception.ApplicationException;
import com.process.sh4re.domain.exception.mapper.HttpStatusMapper;
import com.process.sh4re.domain.common.statuscode.CommonStatusCode;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResponse> handleApplicationException(
            ApplicationException ex
    ) {
        StatusCode statusCode = ex.getStatusCode();
        HttpStatus httpStatus = HttpStatusMapper.toHttpStatus(statusCode);

        return ResponseEntity
                .status(httpStatus)
                .body(ErrorResponse.of(statusCode));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex
    ) {
        StatusCode statusCode = CommonStatusCode.INTERNAL_SERVER_ERROR;
        HttpStatus httpStatus = HttpStatusMapper.toHttpStatus(statusCode);

        return ResponseEntity
                .status(httpStatus)
                .body(ErrorResponse.of(statusCode));
    }
}
