package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.application.mapper.GetUserProfileDataMapper;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetUserProfileUseCase {
  private final UserRepository userRepository;
  private final GetCurrentClassPlacementUseCase getCurrentClassPlacementUseCase;

  public GetUserProfileData.Result execute(GetUserProfileData.Command command) {
    User user = userRepository.findById(command.userId()).orElseThrow(UserNotFoundException::new);
    Actor actor = new Actor(user.getId(), user.getRole());

    GetCurrentClassPlacementData.Result classPlacementResult = getCurrentClassPlacementUseCase.execute(new GetCurrentClassPlacementData.Command(actor));
    ClassPlacement classPlacement = classPlacementResult.classPlacement();

    return GetUserProfileDataMapper.toResult(user, classPlacement);
  }
}
