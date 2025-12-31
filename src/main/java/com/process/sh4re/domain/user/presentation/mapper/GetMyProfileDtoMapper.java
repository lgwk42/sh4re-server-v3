package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.presentation.dto.GetMyProfileDto;
import com.process.sh4re.domain.user.presentation.vo.SchoolResponseVo;
import org.springframework.stereotype.Component;

@Component
public class GetMyProfileDtoMapper {
    private GetMyProfileDtoMapper() {} // 유틸리티 클래스

    public static GetMyProfileDto.Response toResponse(GetMyProfileData.Result result) {
        SchoolResponseVo schoolResponse = SchoolResponseVo.builder()
            .id(result.school().getSchoolId())
            .name(result.school().getSchoolName())
            .code(result.school().getSchoolCode())
            .build();

        return GetMyProfileDto.Response.builder()
            .id(result.userId())
            .username(result.username())
            .email(result.email())
            .name(result.name())
            .grade(result.grade())
            .classNumber(result.classNumber())
            .studentNumber(result.studentNumber())
            .role(result.role().name())
            .theme(result.theme().name())
            .school(schoolResponse)
            .createdAt(result.createdAt())
            .build();
    }
}
