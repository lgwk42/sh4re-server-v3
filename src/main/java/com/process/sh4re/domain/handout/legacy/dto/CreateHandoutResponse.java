//package com.process.sh4re.domain.handout.legacy.dto;
//
//import com.process.sh4re.domain.handout.domain.Handout;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//@Builder
//public record CreateHandoutResponse(
//        @NotNull(message = "제출 아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "제출 제목은 필수 반환값입니다.")
//        String title
//) {
//    public static CreateHandoutResponse from(Handout handout) {
//        return CreateHandoutResponse.builder()
//                .id(handout.getHandOutId())
//                .title(handout.getHandOutTitle())
//                .build();
//    }
//}