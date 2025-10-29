package com.process.sh4re.dto.handout.getAllHandouts;

import jakarta.validation.constraints.Min;

public record GetAllHandoutsReq(
    @Min(value = 0, message = "페이지 번호는 0 이상이어야 합니다.")
    Integer page,
    
    @Min(value = 1, message = "페이지 크기는 1 이상이어야 합니다.")
    Integer size
) {
    public GetAllHandoutsReq {
        // 기본값 설정
        if (page == null) page = 0;
        if (size == null) size = 10;
    }
}