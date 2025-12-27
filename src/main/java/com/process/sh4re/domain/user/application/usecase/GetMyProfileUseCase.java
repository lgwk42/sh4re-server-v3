package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetMyProfileUseCase {

  private final UserRepository userRepository;

  public GetMyProfileData.Result execute(GetMyProfileData.Command command) {
    return null;
  }
}
