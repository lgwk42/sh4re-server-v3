package com.process.sh4re.domain.group.application.usecase;

import com.process.sh4re.domain.group.application.data.DeleteGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.exception.GroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@RequiredArgsConstructor
public class DeleteGroupUseCase {
    private final GroupRepository groupRepository;
    private final UserGroupRepository userGroupRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public DeleteGroupData.Result deleteGroup(DeleteGroupData.Command command) {
        Group group = groupRepository.findById(command.groupId())
                .orElseThrow(GroupNotFoundException::new);
        Subject subject = group.getSubject();

        // 해당 과목의 소유자(교사)인지 확인
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 그룹에 학생이 속해있는지 확인
        boolean hasStudents = userGroupRepository.existsByGroup_Id(command.groupId());

        // UserGroup은 CASCADE로 자동 삭제됨
        groupRepository.delete(group);

        return new DeleteGroupData.Result(group.getId(), hasStudents);
    }
}
