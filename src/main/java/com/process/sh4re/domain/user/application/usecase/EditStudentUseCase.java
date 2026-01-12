package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.application.data.EditStudentData;
import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.policy.UserManagementPolicy;
import com.process.sh4re.domain.user.repository.UserInfoRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class EditStudentUseCase {

    private final UserRepository userRepository;
    private final UserInfoRepository userInfoRepository;
    private final UserManagementPolicy userManagementPolicy;
    private final GetCurrentStudentInfoUseCase getCurrentStudentInfoUseCase;

    public EditStudentData.Result execute(EditStudentData.Command command) {
        userManagementPolicy.canWrite(command.actor());

        User user = userRepository.findById(command.actor().userId())
            .orElseThrow(UserNotFoundException::new);

        user.changeEmail(command.email());
        user.changeUsername(command.username());
        user.changeName(command.name());

        userRepository.save(user);

        GetCurrentStudentInfoData.Result classPlacementResult = getCurrentStudentInfoUseCase.execute(
            GetCurrentStudentInfoData.Command.builder()
                .actor(command.actor())
                .build()
        );
        UserInfo userInfo = classPlacementResult.userInfo();

        userInfo.changeGrade(command.grade());
        userInfo.changeClassNumber(command.classNumber());
        userInfo.changeStudentNumber(command.studentNumber());

        userInfoRepository.save(userInfo);

        return EditStudentData.Result.builder()
            .userId(user.getId())
            .build();
    }
}
