package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.presentation.dto.GetUserProfileDto;
import com.process.sh4re.domain.user.presentation.vo.SchoolResponseVo;
import org.springframework.stereotype.Component;

@Component
public class GetUserProfileDtoMapper {
    private GetUserProfileDtoMapper() {}

    public static GetUserProfileDto.Response toResponse(GetUserProfileData.Result result) {
        SchoolResponseVo schoolResponse = SchoolResponseVo.builder()
            .id(result.school().getSchoolId())
            .name(result.school().getSchoolName())
            .code(result.school().getSchoolCode())
            .build();

        return GetUserProfileDto.Response.builder()
            .id(result.userId())
            .username(result.username())
            .email(result.email())
            .name(result.name())
            .grade(result.grade())
            .classNumber(result.classNumber())
            .studentNumber(result.studentNumber())
            .role(result.role().name())
            .school(schoolResponse)
            .createdAt(result.createdAt())
            .build();
    }
}
