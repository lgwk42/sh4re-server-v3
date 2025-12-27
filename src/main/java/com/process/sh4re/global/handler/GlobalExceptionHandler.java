package com.process.sh4re.global.handler;

import java.util.HashMap;
import java.util.Map;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.global.dto.ErrorResponse;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.statuscode.CommonStatusCode;
import com.process.sh4re.global.statuscode.StatusCode;
import com.process.sh4re.global.tenant.TenantStatusCode;
import com.process.sh4re.global.exception.ApplicationException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ApiResponse<Void>> handleApplicationException(ApplicationException ex) {
        HttpStatusCode statusCode = ex.getHttpStatusCode();
        ErrorResponse error = ErrorResponse.of(
                statusCode.toString(),
                ex.getMessage() != null ? ex.getMessage() : statusCode.toString()
        );
        return ResponseEntity
                .status(statusCode.value())
                .body(ApiResponse.error(error, HttpStatus.valueOf(statusCode.value())));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> details = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String field = ((FieldError) error).getField();
            String message = error.getDefaultMessage() != null ? error.getDefaultMessage() : "잘못된 입력값 입니다.";
            details.put(field, message);
        });

        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INVALID_ARGUMENT.getCode(),
                "요청값이 유효하지 않습니다.",
                details
        );

        return ResponseEntity
                .status(CommonStatusCode.INVALID_ARGUMENT.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleConstraintViolationException(ConstraintViolationException ex) {
        Map<String, String> details = new HashMap<>();
        ex.getConstraintViolations().forEach(violation -> {
            String fieldName = violation.getPropertyPath().toString();
            String message = violation.getMessage();
            details.put(fieldName, message);
        });

        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INVALID_ARGUMENT.getCode(),
                "요청값이 유효하지 않습니다.",
                details
        );

        return ResponseEntity
                .status(CommonStatusCode.INVALID_ARGUMENT.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Void>> handleMissingServletRequestParameterException(MissingServletRequestParameterException ex) {
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INVALID_ARGUMENT.getCode(),
                "필수 파라미터가 누락되었습니다: " + ex.getParameterName()
        );

        return ResponseEntity
                .status(CommonStatusCode.INVALID_ARGUMENT.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INVALID_ARGUMENT.getCode(),
                "파라미터 타입이 잘못되었습니다: " + ex.getName()
        );

        return ResponseEntity
                .status(CommonStatusCode.INVALID_ARGUMENT.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INVALID_ARGUMENT.getCode(),
                ex.getMessage() != null ? ex.getMessage() : "잘못된 요청 파라미터입니다."
        );

        return ResponseEntity
                .status(CommonStatusCode.INVALID_ARGUMENT.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalState(IllegalStateException ex) {
        if (ex.getMessage().contains("No tenant identifier")) {
            ErrorResponse error = ErrorResponse.of(
                    TenantStatusCode.TENANT_NOT_FOUND.getCode(),
                    TenantStatusCode.TENANT_NOT_FOUND.getMessage()
            );
            return ResponseEntity
                    .status(TenantStatusCode.TENANT_NOT_FOUND.getHttpStatus())
                    .body(ApiResponse.error(error, HttpStatus.BAD_REQUEST));
        }
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INTERNAL_SERVER_ERROR.getCode(),
                CommonStatusCode.INTERNAL_SERVER_ERROR.getMessage()
        );
        return ResponseEntity
                .status(CommonStatusCode.INTERNAL_SERVER_ERROR.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.INTERNAL_SERVER_ERROR));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadCredentialsException(BadCredentialsException ex) {
        ErrorResponse error = ErrorResponse.of(
                AuthStatusCode.INVALID_CREDENTIALS.getCode(),
                AuthStatusCode.INVALID_CREDENTIALS.getMessage()
        );
        return ResponseEntity
                .status(AuthStatusCode.INVALID_CREDENTIALS.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.UNAUTHORIZED));
    }

    @ExceptionHandler(LockedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccountLockedException(LockedException ex) {
        ErrorResponse error = ErrorResponse.of(
                AuthStatusCode.ACCOUNT_LOCKED.getCode(),
                AuthStatusCode.ACCOUNT_LOCKED.getMessage()
        );
        return ResponseEntity
                .status(AuthStatusCode.ACCOUNT_LOCKED.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.FORBIDDEN));
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccountDisabledException(DisabledException ex) {
        ErrorResponse error = ErrorResponse.of(
                AuthStatusCode.ACCOUNT_DISABLED.getCode(),
                AuthStatusCode.ACCOUNT_DISABLED.getMessage()
        );
        return ResponseEntity
                .status(AuthStatusCode.ACCOUNT_DISABLED.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.FORBIDDEN));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNoResourceFoundException(NoResourceFoundException ex) {
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.ENDPOINT_NOT_FOUND.getCode(),
                CommonStatusCode.ENDPOINT_NOT_FOUND.getMessage()
        );
        return ResponseEntity
                .status(CommonStatusCode.ENDPOINT_NOT_FOUND.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.NOT_FOUND));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception ex) {
        log.error("요청 처리 중 에러 발생: {}", ex.getMessage());
        ErrorResponse error = ErrorResponse.of(
                CommonStatusCode.INTERNAL_SERVER_ERROR.getCode(),
                CommonStatusCode.INTERNAL_SERVER_ERROR.getMessage()
        );
        return ResponseEntity
                .status(CommonStatusCode.INTERNAL_SERVER_ERROR.getHttpStatus())
                .body(ApiResponse.error(error, HttpStatus.INTERNAL_SERVER_ERROR));
    }
}
