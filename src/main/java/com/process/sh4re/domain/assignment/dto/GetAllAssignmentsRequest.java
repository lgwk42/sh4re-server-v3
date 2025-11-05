package com.process.sh4re.domain.assignment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record GetAllAssignmentsRequest(
        @NotNull(message = "페이지 번호는 필수 입력값입니다.")
        @Min(value = 0, message = "페이지 번호는 0 이상이어야 합니다.")
        Integer page,

        @NotNull(message = "페이지 크기는 필수 입력값입니다.")
        @Min(value = 1, message = "페이지 크기는 1 이상이어야 합니다.")
        Integer size
) {
    public GetAllAssignmentsRequest {
        // 기본값 설정
        if (page == null) page = 0;
        if (size == null) size = 10;
    }
}