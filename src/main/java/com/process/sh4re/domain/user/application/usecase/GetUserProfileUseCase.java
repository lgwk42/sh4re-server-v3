package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.application.mapper.GetUserProfileDataMapper;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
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
  private final GetCurrentStudentInfoUseCase getCurrentStudentInfoUseCase;

  public GetUserProfileData.Result execute(GetUserProfileData.Command command) {
    User user = userRepository.findById(command.userId()).orElseThrow(UserNotFoundException::new);
    Actor actor = new Actor(user.getId(), user.getRole());

    GetCurrentStudentInfoData.Result studentInfoResult = getCurrentStudentInfoUseCase.execute(new GetCurrentStudentInfoData.Command(actor));
    StudentInfo studentInfo = studentInfoResult.studentInfo();

    return GetUserProfileDataMapper.toResult(user, studentInfo);
  }
}
