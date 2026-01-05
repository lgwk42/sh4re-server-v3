package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.application.mapper.GetMyProfileDataMapper;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetMyProfileUseCase {

  private final UserRepository userRepository;
  private final GetCurrentClassPlacementUseCase getCurrentClassPlacementUseCase;

  public GetMyProfileData.Result execute(GetMyProfileData.Command command) {
    Actor actor = command.actor();
    User user = userRepository.findById(command.actor().userId()).orElseThrow(UserNotFoundException::new);

    GetCurrentClassPlacementData.Result classPlacementResult = getCurrentClassPlacementUseCase.execute(new GetCurrentClassPlacementData.Command(actor));
    ClassPlacement classPlacement = classPlacementResult.classPlacement();

    return GetMyProfileDataMapper.toResult(user, classPlacement);
  }
}
