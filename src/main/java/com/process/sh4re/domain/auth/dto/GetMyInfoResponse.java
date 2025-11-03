package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.Theme;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.domain.Role;

public record GetMyInfoResponse(
        Long id,
        String username,
        String email,
        String name,
        int admissionYear,
        Role role,
        Theme theme,
        Integer grade,
        Integer classNumber,
        Integer studentNumber,
        School school
) {
    public static GetMyInfoResponse from(User user, ClassPlacement classPlacement) {
        return new GetMyInfoResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getName(),
                user.getAdmissionYear(),
                user.getRole(),
                user.getTheme(),
                classPlacement != null ? classPlacement.getGrade() : null,
                classPlacement != null ? classPlacement.getClassNumber() : null,
                classPlacement != null ? classPlacement.getStudentNumber() : null,
                user.getSchool()
        );
    }
}