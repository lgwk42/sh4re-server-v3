package com.process.sh4re.domain.group.application.usecase;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.CreateGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional
@RequiredArgsConstructor
public class CreateGroupUseCase {
    private final GroupRepository groupRepository;
    private final SubjectRepository subjectRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public CreateGroupData.Result createGroup(CreateGroupData.Command command) {
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);

        // 해당 과목의 소유자(교사)인지 확인
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        Group group = Group.builder()
                .name(command.name())
                .year(command.year())
                .grade(command.grade())
                .subject(subject)
                .build();

        Group savedGroup = groupRepository.save(group);

        return new CreateGroupData.Result(savedGroup.getId());
    }
}
