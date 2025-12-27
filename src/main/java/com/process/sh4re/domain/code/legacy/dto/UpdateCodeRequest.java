//package com.process.sh4re.domain.code.legacy.dto;
//
//import com.process.sh4re.domain.code.domain.Code;
//import jakarta.validation.constraints.NotBlank;
//
//public record UpdateCodeRequest(
//        @NotBlank(message = "제목은 필수 입력값입니다.")
//        String title,
//        @NotBlank(message = "언어는 필수 입력값입니다.")
//        String language,
//        @NotBlank(message = "설명은 필수 입력값입니다.")
//        String description,
//        @NotBlank(message = "코드는 필수 입력값입니다.")
//        String code
//) {
//    public Code toEntity(Code existingCode) {
//        existingCode.setTitle(title);
//        existingCode.setLanguage(language);
//        existingCode.setDescription(description);
//        existingCode.setCode(code);
//        return existingCode;
//    }
//}