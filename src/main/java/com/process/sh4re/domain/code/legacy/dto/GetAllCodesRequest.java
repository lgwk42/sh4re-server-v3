//package com.process.sh4re.domain.code.legacy.dto;
//
//import com.process.sh4re.global.annotation.ValidEnum;
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//
//public record GetAllCodesRequest(
//        @NotNull(message = "페이지 번호는 필수 입력값입니다.")
//        @Min(value = 0, message = "페이지 번호는 0 이상이어야 합니다.")
//        Integer page,
//
//        @NotNull(message = "페이지 크기는 필수 입력값입니다.")
//        @Min(value = 1, message = "페이지 크기는 1 이상이어야 합니다.")
//        Integer size,
//
//        @NotBlank(message = "정렬 타입은 필수 입력값입니다.")
//        @ValidEnum(enumClass = SortType.class, message = "정렬 타입은 'LATEST' 또는 'LIKES'만 가능합니다.")
//        String sortType
//) {
//    public GetAllCodesRequest {
//        // 기본값 설정
//        if (page == null) page = 0;
//        if (size == null) size = 10;
//        if (sortType == null || sortType.isEmpty()) sortType = "LATEST";
//    }
//
//    public enum SortType {
//        LATEST, LIKES
//    }
//
//    public SortType getSortTypeEnum() {
//        try {
//            return SortType.valueOf(sortType.toUpperCase());
//        } catch (IllegalArgumentException e) {
//            return SortType.LATEST;
//        }
//    }
//}