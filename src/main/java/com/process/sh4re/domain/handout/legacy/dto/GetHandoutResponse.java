//package com.process.sh4re.domain.handout.legacy.dto;
//
//import java.time.LocalDateTime;
//
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.handout.domain.Handout;
//import com.process.sh4re.domain.subject.domain.Subject;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//@Builder
//public record GetHandoutResponse(
//        @NotNull(message = "아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "제목은 필수 반환값입니다.")
//        String title,
//        @NotBlank(message = "설명은 필수 반환값입니다.")
//        String description,
//        @NotNull(message = "저자 정보는 필수 반환값입니다.")
//        User author,
//        @NotBlank(message = "파일 주소 정보은 필수 반환값입니다.")
//        String fileUrl,
//        @NotNull(message = "과목 정보는 필수 반환값입니다.")
//        Subject subject,
//        @NotNull(message = "생성 일자 정보는 필수 반환값입니다.")
//        LocalDateTime createdAt,
//        @NotNull(message = "수정 일자 정보는 필수 반환값입니다.")
//        LocalDateTime updatedAt
//) {
//    public static GetHandoutResponse from(Handout handout, User author) {
//        return GetHandoutResponse.builder()
//                .id(handout.getId())
//                .title(handout.getTitle())
//                .description(handout.getDescription())
//                .author(author)
//                .fileUrl(handout.getFileUrl())
//                .subject(handout.getSubject())
//                .createdAt(handout.getCreatedAt())
//                .updatedAt(handout.getUpdatedAt())
//                .build();
//    }
//}