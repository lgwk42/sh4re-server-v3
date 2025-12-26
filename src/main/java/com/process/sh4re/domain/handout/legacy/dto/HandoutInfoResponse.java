//package com.process.sh4re.domain.handout.legacy.dto;
//
//import com.process.sh4re.domain.handout.domain.Handout;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//@Builder
//public record HandoutInfoResponse(
//        @NotNull(message = "과제 제출 아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "과제 제출 제목는 필수 반환값입니다.")
//        String title,
//        @NotBlank(message = "과제 제출 설명은 필수 반환값입니다.")
//        String description,
//        @NotBlank(message = "과제 제출 첨수파일 링크는 필수 반환값입니다.")
//        String fileUrl,
//        @NotNull(message = "저자 아이디는 필수 반환값입니다.")
//        Long authorId,
//        @NotNull(message = "단원 정보는 필수 반환값입니다.")
//        UnitResponse unit
//) {
//    public static HandoutInfoResponse from(Handout handout) {
//        return HandoutInfoResponse.builder()
//                .id(handout.getHandOutId())
//                .title(handout.getHandOutTitle())
//                .description(handout.getHandOutDescription())
//                .fileUrl(handout.getHandOutFileUrl())
//                .authorId(handout.getUser().getUserId())
//                .unit(UnitResponse.from(handout.getUnit()))
//                .build();
//    }
//}
