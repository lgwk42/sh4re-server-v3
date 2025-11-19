package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.Theme;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.domain.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Map;

@Builder
public record GetMyInfoResponse(
        @NotNull(message = "아이디는 필수 반환값입니다.")
        Long id,
        @NotBlank(message = "유저 이름을 비워둘 수 없습니다.")
        String username,
        @NotBlank(message = "아이디을 비워둘 수 없습니다.")
        String email,
        @NotBlank(message = "이름을 비워둘 수 없습니다.")
        String name,
        @NotNull(message = "등록년도는 필수 반환값입니다.")
        Integer admissionYear,
        @NotNull(message = "역할 및 권한은 필수 반환값입니다.")
        Role role,
        @NotNull(message = "UI 테마는 필수 반환값입니다.")
        Theme theme,
        @NotNull(message = "학년은 필수 반환값입니다.")
        Integer grade,
        @NotNull(message = "반 정보는 필수 반환값입니다.")
        Integer classNumber,
        @NotNull(message = "학번은 필수 반환값입니다.")
        Integer studentNumber,
        @NotNull(message = "학교정보는 필수 반환값입니다.")
        School school
) {
    public static GetMyInfoResponse from(Map<User, ClassPlacement> response) {
        Map.Entry<User, ClassPlacement> entry = response.entrySet().iterator().next();
        User user = entry.getKey();
        ClassPlacement classPlacement = entry.getValue();

        return GetMyInfoResponse.builder()
                .id(user.getUserId())
                .username(user.getUserUsername())
                .email(user.getUserEmail())
                .name(user.getUserName())
                .admissionYear(user.getUserAdmissionYear())
                .role(user.getUserRole())
                .theme(user.getUserTheme())
                .grade(classPlacement != null ? classPlacement.getClassPlacementUserGrade() : null)
                .classNumber(classPlacement != null ? classPlacement.getClassPlacementUserClassNumber() : null)
                .studentNumber(classPlacement != null ? classPlacement.getClassPlacementUserStudentNumber() : null)
                .school(user.getUserSchool())
                .build();
    }
}