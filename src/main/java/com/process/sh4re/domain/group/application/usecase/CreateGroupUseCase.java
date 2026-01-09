package com.process.sh4re.domain.group.application.usecase;

import com.process.sh4re.domain.group.application.data.CreateGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@RequiredArgsConstructor
public class CreateGroupUseCase {
    private final GroupRepository groupRepository;
    private final SubjectRepository subjectRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;
    private final UserRepository userRepository;

    public CreateGroupData.Result createGroup(CreateGroupData.Command command) {
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);

        // 해당 과목의 소유자(교사)인지 확인
        subjectAccessPolicy.assertCanModify(command.actor(), subject);


        User owner = userRepository.findById(command.actor().userId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        Group group = Group.builder()
            .name(command.name())
            .year(command.year())
            .grade(command.grade())
            .subject(subject)
            .owner(owner)
            .build();

        Group savedGroup = groupRepository.save(group);

        // 참고: UserGroup은 사용자-그룹 각각의 가입 행을 나타냅니다. 빈 플레이스홀더는 생성하지 않습니다.

        return new CreateGroupData.Result(savedGroup.getId());
    }
}
