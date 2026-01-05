package com.process.sh4re.domain.user.presentation.vo;

import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import lombok.Builder;

@Builder
public record ManagedStudentVo(
    Long id,
    String username,
    String email,
    String name,
    Integer grade,
    Integer classNumber,
    Integer studentNumber
) {

    public static ManagedStudentVo from(User user, StudentInfo studentInfo) {
        return ManagedStudentVo.builder()
            .id(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .name(user.getName())
            .grade(studentInfo.getGrade())
            .classNumber(studentInfo.getClassInfo().getClassNumber())
            .studentNumber(studentInfo.getStudentNumber())
            .build();
    }
}
