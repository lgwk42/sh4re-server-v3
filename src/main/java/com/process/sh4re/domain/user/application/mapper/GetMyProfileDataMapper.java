package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetMyProfileDataMapper {

    private GetMyProfileDataMapper() {}

    public static GetMyProfileData.Result toResult(User user, UserInfo userInfo) {
        return GetMyProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(userInfo.getGrade())
            .classNumber(userInfo.getClassInfo().getClassNumber())
            .studentNumber(userInfo.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .theme(user.getTheme())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
