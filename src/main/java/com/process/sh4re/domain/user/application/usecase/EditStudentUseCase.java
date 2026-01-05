package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.application.data.EditStudentData;
import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.application.data.GetOrCreateClassInfoData;
import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.ClassInfoNotFoundException;
import com.process.sh4re.domain.user.policy.UserManagementPolicy;
import com.process.sh4re.domain.user.repository.ClassInfoRepository;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;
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
    private final StudentInfoRepository studentInfoRepository;
    private final UserManagementPolicy userManagementPolicy;
    private final GetCurrentStudentInfoUseCase getCurrentClassPlacementUseCase;
    private final ClassInfoRepository classInfoRepository;
    private final GetOrCreateClassInfoUseCase getOrCreateClassInfoUseCase;

    public EditStudentData.Result execute(EditStudentData.Command command) {
        userManagementPolicy.canWrite(command.actor());

        User user = userRepository.findById(command.actor().userId())
            .orElseThrow(UserNotFoundException::new);

        user.changeEmail(command.email());
        user.changeUsername(command.username());
        user.changeName(command.name());

        userRepository.save(user);

        StudentInfo studentInfo;
        try {
            GetCurrentStudentInfoData.Result classPlacementResult = getCurrentClassPlacementUseCase.execute(
                GetCurrentStudentInfoData.Command.builder()
                    .actor(command.actor())
                    .build()
            );
            studentInfo = classPlacementResult.studentInfo();
        } catch(ClassInfoNotFoundException e) {
            studentInfo = StudentInfo.builder()
                .user(user)
                .year(LocalDateTime.now().getYear())
                .build();

        }

        ClassInfo classInfo = getOrCreateClassInfoUseCase.execute(
            new GetOrCreateClassInfoData.Command(
                LocalDateTime.now().getYear(), command.grade(), command.classNumber()
            )
        ).classInfo();

        studentInfo.changeGrade(command.grade());
        studentInfo.changeClassInfo(classInfo);
        studentInfo.changeStudentNumber(command.studentNumber());

        studentInfoRepository.save(studentInfo);

        return EditStudentData.Result.builder()
            .userId(user.getId())
            .build();
    }
}
