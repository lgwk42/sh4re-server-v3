package com.process.sh4re.domain.auth.application.mapper;

import com.process.sh4re.domain.auth.application.data.SignUpResult;
import com.process.sh4re.domain.user.domain.entity.User;

public class SignUpDataMapper {

  private SignUpDataMapper() {}

  public static SignUpResult toResult(User user) {
    return SignUpResult.builder()
        .userId(user.getId())
        .build();
  }
}
