package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetUserProfileUseCase {

  private final UserRepository userRepository;

  public GetUserProfileData.Result execute(GetUserProfileData.Command command) {
    return null;
  }
}
