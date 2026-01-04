package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetMyProfileDataMapper {

    private GetMyProfileDataMapper() {}

    public static GetMyProfileData.Result toResult(User user, ClassPlacement classPlacement) {
        return GetMyProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(classPlacement.getGrade())
            .classNumber(classPlacement.getClassNumber())
            .studentNumber(classPlacement.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .theme(user.getTheme())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
