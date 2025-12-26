//package com.process.sh4re.domain.handout.legacy.dto;
//
//import com.process.sh4re.domain.unit.domain.Unit;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//@Builder
//public record UnitResponse(
//        @NotNull(message = "단원 아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "단원 제목은 필수 반환값입니다.")
//        String title,
//        @NotNull(message = "단원 인덱스는 필수 반환값입니다.")
//        Integer orderIndex
//) {
//    public static UnitResponse from(Unit unit) {
//        return UnitResponse.builder()
//                .id(unit.getUnitId())
//                .title(unit.getUnitTitle())
//                .orderIndex(unit.getUnitOrderIndex())
//                .build();
//    }
//}
