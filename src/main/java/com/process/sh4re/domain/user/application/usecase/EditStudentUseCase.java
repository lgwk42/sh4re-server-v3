package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.user.application.data.EditStudentData;
import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.data.RegisterStudentData;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.ClassPlacementNotFoundException;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.policy.UserManagementPolicy;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class EditStudentUseCase {

    private final UserRepository userRepository;
    private final ClassPlacementRepository classPlacementRepository;
    private final UserManagementPolicy userManagementPolicy;
    private final GetCurrentClassPlacementUseCase getCurrentClassPlacementUseCase;

    public EditStudentData.Result execute(EditStudentData.Command command) {
        userManagementPolicy.canWrite(command.actor());

        User user = userRepository.findById(command.actor().userId())
            .orElseThrow(UserNotFoundException::new);

        user.changeEmail(command.email());
        user.changeUsername(command.username());
        user.changeName(command.name());

        userRepository.save(user);

        ClassPlacement classPlacement;
        try {
            GetCurrentClassPlacementData.Result classPlacementResult = getCurrentClassPlacementUseCase.execute(
                GetCurrentClassPlacementData.Command.builder()
                    .actor(command.actor())
                    .build()
            );
            classPlacement = classPlacementResult.classPlacement();
        } catch(ClassPlacementNotFoundException e) {
            classPlacement = ClassPlacement.builder()
                .userId(user.getId())
                .year(LocalDateTime.now().getYear())
                .build();

        }

        classPlacement.changeGrade(command.grade());
        classPlacement.changeClassNumber(command.classNumber());
        classPlacement.changeStudentNumber(command.studentNumber());

        classPlacementRepository.save(classPlacement);

        return EditStudentData.Result.builder()
            .userId(user.getId())
            .build();
    }
}
