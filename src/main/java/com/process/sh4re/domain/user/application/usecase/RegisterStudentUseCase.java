package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpCommand;
import com.process.sh4re.domain.auth.application.data.SignUpResult;
import com.process.sh4re.domain.auth.application.usecase.SignUpUseCase;
import com.process.sh4re.domain.user.application.data.RegisterStudentData;
import com.process.sh4re.domain.user.policy.UserManagementPolicy;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class RegisterStudentUseCase {

    private final UserRepository userRepository;
    private final SignUpUseCase signUpUseCase;
    private final UserManagementPolicy userManagementPolicy;

    public RegisterStudentData.Result execute(RegisterStudentData.Command command) {
        userManagementPolicy.canWrite(command.actor());

        SignUpCommand signUpCommand = SignUpCommand.builder()
            .username(command.username())
            .password("defaultPassword1234!") // TODO: 기본 비밀번호는 랜덤으로 해야 함.
            .email(command.email())
            .name(command.name())
            .grade(command.grade())
            .classNumber(command.classNumber())
            .studentNumber(command.studentNumber())
            .build();

        SignUpResult signUpResult = signUpUseCase.signUp(signUpCommand);

        return RegisterStudentData.Result.builder()
            .userId(signUpResult.userId())
            .build();
    }
}
