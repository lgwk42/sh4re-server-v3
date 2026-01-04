package com.process.sh4re.domain.user.application.usecase;


import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.application.mapper.ChangeThemeDataMapper;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class ChangeThemeUseCase {

  private final UserRepository userRepository;

  public ChangeThemeData.Result execute(ChangeThemeData.Command command, Actor actor) {
    User user = userRepository.findById(actor.userId()).orElseThrow(UserNotFoundException::new);

    user.changeTheme(command.theme());
    User newUser = userRepository.save(user);

    return ChangeThemeDataMapper.toResult(newUser);
  }
}
