package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;

public class GetMyProfileDataMapper {

    private GetMyProfileDataMapper() {}

    public static GetMyProfileData.Result toResult(User user, StudentInfo studentInfo) {
        return GetMyProfileData.Result.builder()
            .userId(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(studentInfo.getGrade())
            .classNumber(studentInfo.getClassInfo().getClassNumber())
            .studentNumber(studentInfo.getStudentNumber())
            .admissionYear(user.getAdmissionYear())
            .role(user.getRole())
            .theme(user.getTheme())
            .school(user.getSchool())
            .createdAt(user.getCreatedAt())
            .build();
    }
}
