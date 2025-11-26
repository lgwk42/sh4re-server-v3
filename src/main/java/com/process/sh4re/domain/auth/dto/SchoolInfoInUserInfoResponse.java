package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.school.domain.School;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record SchoolInfoInUserInfoResponse(
        @NotNull(message = "학교 아이디는 필수 반환값입니다.")
        Long id,
        @NotBlank(message = "학교 이름은 필수 반환값입니다.")
        String name,
        @NotBlank(message = "학교 코드은 필수 반환값입니다.")
        String code
) {
    public static SchoolInfoInUserInfoResponse from(School school) {
        return SchoolInfoInUserInfoResponse.builder()
                .id(school.getSchoolId())
                .name(school.getSchoolName())
                .code(school.getSchoolCode())
                .build();
    }
}
