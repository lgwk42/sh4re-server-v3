package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.application.mapper.GetMyProfileDataMapper;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetMyProfileUseCase {

  private final UserRepository userRepository;
  private final GetCurrentStudentInfoUseCase getCurrentClassPlacementUseCase;

  public GetMyProfileData.Result execute(GetMyProfileData.Command command) {
    Actor actor = command.actor();
    User user = userRepository.findById(command.actor().userId()).orElseThrow(
        UserNotFoundException::new);

    GetCurrentStudentInfoData.Result studentInfoResult = getCurrentClassPlacementUseCase.execute(new GetCurrentStudentInfoData.Command(actor));
    StudentInfo studentInfo = studentInfoResult.studentInfo();

    return GetMyProfileDataMapper.toResult(user, studentInfo);
  }
}
