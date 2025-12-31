package com.process.sh4re.domain.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        T data,
        Boolean success,
        String message,
        ErrorResponse error,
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

    public static ApiResponse<Void> error(ErrorResponse error) {
        return ApiResponse.<Void>builder()
                .error(error)
                .build();
    }
}