package com.process.sh4re.global.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Map;

@Builder
public record ApiResponse<T>(
        @NotNull(message = "해당 정보는 필수 반환값입니다.")
        T data,
        @NotNull(message = "해당 정보는 필수 반환값입니다.")
        Boolean success,
        String message,
        ErrorResponse error
) {
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .data(data)
                .success(true)
                .message(null)
                .error(null)
                .build();
    }

    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .data(null)
                .success(true)
                .message(message)
                .error(null)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .data(data)
                .success(true)
                .message(message)
                .error(null)
                .build();
    }

    public static ApiResponse<Void> error(String code, String message) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(ErrorResponse.of(code, message))
                .build();
    }

    public static ApiResponse<Void> error(String code, String message, Map<String, String> details) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(ErrorResponse.of(code, message, details))
                .build();
    }

    public static ApiResponse<Void> error(ErrorResponse error) {
        return ApiResponse.<Void>builder()
                .data(null)
                .success(false)
                .message(null)
                .error(error)
                .build();
    }
}