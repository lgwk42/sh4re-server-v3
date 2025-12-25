package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;

public class ChangeThemeMapper {

  private ChangeThemeMapper() {}

  public static ChangeThemeDto.Response toResponse(ChangeThemeData.Result result) {
    return ChangeThemeDto.Response.builder()
        .theme(result.theme().name())
        .build();
  }

}
