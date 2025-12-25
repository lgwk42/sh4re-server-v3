package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.presentation.dto.GetMyProfileDto;


public class GetMyProfileMapper {

  private GetMyProfileMapper() {} // 유틸리티 클래스

  public static GetMyProfileDto.Response toResponse(GetMyProfileData.Result result) {
    GetMyProfileDto.SchoolResponse schoolResponse = GetMyProfileDto.SchoolResponse.builder()
        .id(result.school().getSchoolId())
        .name(result.school().getSchoolName())
        .code(result.school().getSchoolCode())
        .build();

    return GetMyProfileDto.Response.builder()
        .username(result.username())
        .email(result.email())
        .name(result.name())
        .grade(0)
        .classNumber(0)
        .studentNumber(0)
        .role(result.role().name())
        .theme(result.theme().name())
        .school(schoolResponse)
        .createdAt(result.createdAt())
        .build();
  }
}
