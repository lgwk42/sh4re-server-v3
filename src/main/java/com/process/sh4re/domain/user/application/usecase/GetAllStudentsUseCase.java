package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.application.data.GetAllStudentsData;
import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.mapper.GetAllStudentsDataMapper;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.policy.UserManagementPolicy;
import com.process.sh4re.domain.user.presentation.vo.ManagedStudentVo;
import com.process.sh4re.domain.user.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetAllStudentsUseCase {

    private final UserRepository userRepository;
    private final UserManagementPolicy userManagementPolicy;
    private final GetCurrentClassPlacementUseCase getCurrentClassPlacementUseCase;

    public GetAllStudentsData.Result execute(GetAllStudentsData.Command command) {
        userManagementPolicy.canRead(command.actor());

        List<User> users = userRepository.findAll();
        List<ManagedStudentVo> students = users.stream()
            .filter(u -> u.getRole() == Role.STUDENT)
            .map(u -> ManagedStudentVo.from(
                u,
                getCurrentClassPlacementUseCase.execute(
                    new GetCurrentClassPlacementData.Command(
                        new Actor(u.getId(), u.getRole())
                    )
                ).classPlacement()
            ))
            .toList();

        return GetAllStudentsDataMapper.toResult(students);
    }
}
