package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetUserProfileDataMapper {

    private GetUserProfileDataMapper() {}

    public static GetUserProfileData.Result toResult(User user, UserInfo userInfo) {
        return GetUserProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(userInfo.getGrade())
            .classNumber(userInfo.getClassInfo().getClassNumber())
            .studentNumber(userInfo.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
