package com.process.sh4re.global.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record ApiResponse<T>(
        @NotNull(message = "해당 정보는 필수 반환값입니다.")
        T data,
        @NotNull(message = "예외 정보는 필수 반환값입니다.")
        ErrorResponse error
) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(data, null);
    }

    public static ApiResponse<Void> error(String code, String message) {
        return new ApiResponse<>(null, ErrorResponse.of(code, message));
    }

    public static ApiResponse<Void> error(String code, String message, Map<String, String> details) {
        return new ApiResponse<>(null, ErrorResponse.of(code, message, details));
    }

    public static ApiResponse<Void> error(ErrorResponse error) {
        return new ApiResponse<>(null, error);
    }
}

