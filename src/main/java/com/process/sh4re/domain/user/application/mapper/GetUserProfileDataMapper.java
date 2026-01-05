package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetUserProfileDataMapper {

    private GetUserProfileDataMapper() {}

    public static GetUserProfileData.Result toResult(User user, StudentInfo studentInfo) {
        return GetUserProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(studentInfo.getGrade())
            .classNumber(studentInfo.getClassInfo().getClassNumber())
            .studentNumber(studentInfo.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
