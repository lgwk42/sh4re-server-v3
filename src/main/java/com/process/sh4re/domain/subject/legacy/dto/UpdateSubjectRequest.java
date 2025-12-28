//package com.process.sh4re.domain.subject.legacy.dto;
//
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import org.hibernate.validator.constraints.Length;
//import com.process.sh4re.domain.subject.domain.entity.Subject;
//
//@JsonIgnoreProperties(ignoreUnknown = true)
//public record UpdateSubjectRequest(
//        @NotNull(message = "아이디는 필수 입력값입니다.")
//        Long id,
//
//        @NotBlank(message = "이름은 필수 입력값입니다.")
//        @Length(min = 2, max = 20, message = "과목명은 2자 이상 20자 이하여야 합니다.")
//        String name,
//
//        @NotBlank(message = "설명은 필수 입력값입니다.")
//        String description,
//
//        @NotNull(message = "학년은 필수 입력값입니다.")
//        @Max(value = 3, message = "학년은 1~3학년만 입력할 수 있습니다.")
//        @Min(value = 1, message = "학년은 1~3학년만 입력할 수 있습니다.")
//        Integer grade,
//
//        @NotNull(message = "반 정보는 필수 입력값입니다.")
//        @Max(value = 100, message = "반은 1~100학년만 입력할 수 있습니다.")
//        @Min(value = 1, message = "반은 1~100반만 입력할 수 있습니다.")
//        Integer classNumber,
//
//        @NotNull(message = "연도는 필수 입력값입니다.")
//        Integer year
//) {
//    public Subject toEntity(Subject subject) {
//        if (this.name() != null) subject.setName(this.name());
//        if (this.description() != null) subject.setDescription(this.description());
//        if (this.grade() != null) subject.setGrade(this.grade());
//        if (this.classNumber() != null) subject.setClassNumber(this.classNumber());
//        if (this.year() != null) subject.setSchoolYear(this.year());
//        return subject;
//    }
//}
