package com.process.sh4re.domain.auth.application.mapper;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.user.domain.entity.User;

public class SignUpDataMapper {

  private SignUpDataMapper() {}

  public static SignUpData.Result toResult(User user) {
    return SignUpData.Result.builder()
        .userId(user.getId())
        .build();
  }
}
