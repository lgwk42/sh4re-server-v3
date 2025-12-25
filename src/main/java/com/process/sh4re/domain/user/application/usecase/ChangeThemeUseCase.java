package com.process.sh4re.domain.user.application.usecase;


import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class ChangeThemeUseCase {

  private final UserRepository userRepository;

  public ChangeThemeData.Result execute(ChangeThemeData.Command command) {
    return null;
  }
}
