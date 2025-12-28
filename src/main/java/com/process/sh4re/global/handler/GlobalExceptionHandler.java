package com.process.sh4re.global.handler;

import com.process.sh4re.global.dto.ErrorResponse;
import com.process.sh4re.global.exception.ApplicationException;
import com.process.sh4re.global.mapper.HttpStatusMapper;
import com.process.sh4re.global.statuscode.CommonStatusCode;
import com.process.sh4re.global.statuscode.StatusCode;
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
