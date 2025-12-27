//package com.process.sh4re.domain.code.legacy.dto;
//
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.code.domain.Code;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//import java.time.format.DateTimeFormatter;
//
//@Builder
//public record GetCodeResponse(
//        @NotNull(message = "아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "제목은 필수 입력값입니다.")
//        String title,
//        @NotNull(message = "유저 정보는 필수 반환값입니다.")
//        User author,
//        @NotBlank(message = "언어 정보은 필수 입력값입니다.")
//        String language,
//        @NotBlank(message = "설명은 필수 입력값입니다.")
//        String description,
//        @NotBlank(message = "코드는 필수 입력값입니다.")
//        String code,
//        @NotNull(message = "좋아요 수는 필수 반환값입니다.")
//        Long likeCount,
//        @NotNull(message = "유저가 좋아요를 누른지에 대한 정보는 필수 반환값입니다.")
//        Boolean isLikedByUser,
//        @NotNull(message = "반 정보는 필수 반환값입니다.")
//        ClassPlacement classInfo,
//        @NotBlank(message = "과제 제목은 필수 입력값입니다.")
//        String assignmentTitle,
//        @NotBlank(message = "작성 일자는 필수 입력값입니다.")
//        String createdAt,
//        @NotBlank(message = "수정 일자는 필수 입력값입니다.")
//        String updatedAt
//) {
//    public static GetCodeResponse from(Code code, Long likeCount, Boolean isLikedByUser, User author, ClassPlacement classInfo) {
//        String assignmentTitle = code.getAssignment() != null
//                ? code.getAssignment().getTitle()
//                : "";
//
//        return GetCodeResponse.builder()
//                .id(code.getId())
//                .title(code.getTitle())
//                .author(author)
//                .classInfo(classInfo)
//                .assignmentTitle(assignmentTitle)
//                .code(code.getCode())
//                .likeCount(likeCount)
//                .assignmentTitle(assignmentTitle)
//                .createdAt(code.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
//                .updatedAt(code.getUpdatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
//                .build();
//    }
//}