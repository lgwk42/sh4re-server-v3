//package com.process.sh4re.domain.code.legacy.dto;
//
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import com.process.sh4re.domain.assignment.domain.Assignment;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.code.domain.Code;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//
//import java.time.LocalDate;
//
//@JsonIgnoreProperties(ignoreUnknown = true)
//public record CreateCodeRequest(
//        @NotBlank(message = "제목은 필수 입력값입니다.")
//        String title,
//        @NotBlank(message = "언어는 필수 입력값입니다.")
//        String language,
//        @NotBlank(message = "설명은 필수 입력값입니다.")
//        String description,
//        @NotBlank(message = "코드는 필수 입력값입니다.")
//        String code,
//        @NotNull(message = "과제 아이디는 필수 입력값입니다.")
//        Long assignmentId,
//        // 이새끼 뭐냐 안 쓰는거 같은데
//        Boolean useAIDescription
//) {
//    public Code toEntity(Long authorId, ClassPlacement classPlacement, Assignment assignment) {
//        return toEntityWithDescription(authorId, classPlacement, assignment, this.description);
//    }
//
//    public Code toEntityWithDescription(Long authorId, ClassPlacement classPlacement, Assignment assignment, String finalDescription) {
//        return Code.builder()
//                .title(title)
//                .language(language)
//                .description(finalDescription)
//                .code(code)
//                .classPlacement(classPlacement)
//                .assignment(assignment)
//                .schoolYear(LocalDate.now().getYear())
//                .authorId(authorId)
//                .build();
//    }
//}