package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetUserProfileDataMapper {

    private GetUserProfileDataMapper() {}

    public static GetUserProfileData.Result toResult(User user, ClassPlacement classPlacement) {
        return GetUserProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(classPlacement.getGrade())
            .classNumber(classPlacement.getClassNumber())
            .studentNumber(classPlacement.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
