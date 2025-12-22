package com.process.sh4re.global.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.springframework.http.HttpStatus;

import java.util.Map;

@Builder
public record ApiResponse<T>(
        @NotNull(message = "해당 정보는 필수 반환값입니다.")
        T data,
        @NotNull(message = "해당 정보는 필수 반환값입니다.")
        Boolean success,
        String message,
        ErrorResponse error,
        @NotNull(message = "상태 코드는 필수 반환값입니다.")
        Integer status
) {
    public static <T> ApiResponse<T> success(T data, HttpStatus status) {
        return ApiResponse.<T>builder()
                .data(data)
                .success(true)
                .message(null)
                .error(null)
                .status(status.value())
                .build();
    }

    public static <T> ApiResponse<T> success(String message, HttpStatus status) {
        return ApiResponse.<T>builder()
                .data(null)
                .success(true)
                .message(message)
                .error(null)
                .status(status.value())
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message, HttpStatus status) {
        return ApiResponse.<T>builder()
                .data(data)
                .success(true)
                .message(message)
                .error(null)
                .status(status.value())
                .build();
    }

    public static ApiResponse<Void> error(String code, String message, HttpStatus status) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(ErrorResponse.of(code, message))
                .status(status.value())
                .build();
    }

    public static ApiResponse<Void> error(String code, String message, Map<String, String> details, HttpStatus status) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(ErrorResponse.of(code, message, details))
                .status(status.value())
                .build();
    }

    public static ApiResponse<Void> error(ErrorResponse error, HttpStatus status) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(error)
                .status(status.value())
                .build();
    }
}