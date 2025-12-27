//package com.process.sh4re.domain.code.legacy.dto;
//
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.code.domain.Code;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//import org.springframework.data.domain.Page;
//
//import java.time.format.DateTimeFormatter;
//import java.util.List;
//
//@Builder
//public record GetAllCodesResponse(
//        @NotNull(message = "코드 리스트는 필수 반환값입니다.")
//        List<CodeDto> codes,
//        @NotNull(message = "페이지 정보는 필수 반환값입니다.")
//        PageInfo pageInfo
//) {
//    public static GetAllCodesResponse from(List<CodeWithDetails> codeDetails, PageInfo pageInfo) {
//        return GetAllCodesResponse.builder()
//                .codes(codeDetails.stream().map(CodeDto::from).toList())
//                .pageInfo(pageInfo)
//                .build();
//    }
//
//    @Builder
//    public record PageInfo(
//            @NotNull(message = "현재 페이지는 필수 반환값입니다.")
//            Integer currentPage,
//            @NotNull(message = "전체 페이지는 필수 반환값입니다.")
//            Integer totalPages,
//            @NotNull(message = "총 요소는 필수 반환값입니다.")
//            Long totalElements,
//            @NotNull(message = "코드 리스트는 필수 반환값입니다.")
//            Integer size,
//            @NotNull(message = "다음 페이지의 존재 유무 정보는 필수 반환값입니다.")
//            Boolean hasNext,
//            @NotNull(message = "이전 페이지의 존재 유무 정보는 필수 반환값입니다.")
//            Boolean hasPrevious
//    ) {
//        public static PageInfo from(Page<Code> codePage) {
//            return PageInfo.builder()
//                    .currentPage(codePage.getNumber())
//                    .totalPages(codePage.getTotalPages())
//                    .totalElements(codePage.getTotalElements())
//                    .size(codePage.getSize())
//                    .hasNext(codePage.hasNext())
//                    .hasPrevious(codePage.hasPrevious())
//                    .build();
//        }
//    }
//
//    @Builder
//    public record CodeWithDetails(
//            @NotNull(message = "코드 정보는 필수 반환값입니다.")
//            Code code,
//            @NotNull(message = "좋아요 수는 필수 반환값입니다.")
//            Long likeCount,
//            @NotNull(message = "저자 정보는 필수 반환값입니다.")
//            User author,
//            @NotNull(message = "반 정보는 필수 반환값입니다.")
//            ClassPlacement classInfo
//    ) {
//        public static CodeWithDetails from(Code code, Long likeCount, User author, ClassPlacement classInfo) {
//            return CodeWithDetails.builder()
//                    .code(code)
//                    .likeCount(likeCount)
//                    .author(author)
//                    .classInfo(classInfo)
//                    .build();
//        }
//    }
//}
//
//@Builder
//record CodeDto(
//        @NotNull(message = "코드 아이디는 필수 반환값입니다.")
//        Long id,
//        @NotBlank(message = "제목은 필수 반환값입니다.")
//        String title,
//        @NotNull(message = "저자 정보는 필수 반환값입니다.")
//        User author,
//        @NotNull(message = "반 정보는 필수 반환값입니다.")
//        ClassPlacement classInfo,
//        @NotBlank(message = "언어 정보는 필수 반환값입니다.")
//        String language,
//        @NotBlank(message = "코드는 필수 반환값입니다.")
//        String code,
//        @NotNull(message = "좋아요 수는 필수 반환값입니다.")
//        Long likeCount,
//        @NotBlank(message = "과제 제목는 필수 반환값입니다.")
//        String assignmentTitle,
//        @NotBlank(message = "생성 일자 정보는 필수 반환값입니다.")
//        String createdAt,
//        @NotBlank(message = "수정 일자 정보는 필수 반환값입니다.")
//        String updatedAt
//) {
//    public static CodeDto from(GetAllCodesResponse.CodeWithDetails details) {
//        Code code = details.code();
//        String assignmentTitle = code.getAssignment() != null
//                ? code.getAssignment().getTitle()
//                : "";
//
//        return CodeDto.builder()
//                .id(code.getId())
//                .title(code.getTitle())
//                .author(details.author())
//                .classInfo(details.classInfo())
//                .assignmentTitle(assignmentTitle)
//                .code(code.getCode())
//                .likeCount(details.likeCount())
//                .assignmentTitle(assignmentTitle)
//                .createdAt(code.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
//                .updatedAt(code.getUpdatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
//                .build();
//    }
//}