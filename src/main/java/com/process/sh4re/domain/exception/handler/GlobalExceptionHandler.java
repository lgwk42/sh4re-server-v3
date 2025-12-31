package com.process.sh4re.domain.exception.handler;

import com.process.sh4re.domain.common.dto.ErrorResponse;
import com.process.sh4re.domain.common.exception.ApplicationException;
import com.process.sh4re.domain.exception.mapper.HttpStatusMapper;
import com.process.sh4re.domain.common.statuscode.CommonStatusCode;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import com.process.sh4re.global.util.HttpRequestEndpointUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final HttpRequestEndpointUtil httpRequestEndpointUtil;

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
            Exception ex,
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        // invalid endpoint인 경우 response를 직접 작성하고 종료
        if(httpRequestEndpointUtil.isInvalidEndpointThenSetResponse(request, response)) return null;

        log.error("Unhandled exception occurred", ex);

        StatusCode statusCode = CommonStatusCode.INTERNAL_SERVER_ERROR;
        HttpStatus httpStatus = HttpStatusMapper.toHttpStatus(statusCode);

        return ResponseEntity
                .status(httpStatus)
                .body(ErrorResponse.of(statusCode));
    }
}
