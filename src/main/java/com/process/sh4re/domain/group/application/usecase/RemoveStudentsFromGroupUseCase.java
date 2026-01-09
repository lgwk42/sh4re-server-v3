package com.process.sh4re.domain.group.application.usecase;

import com.process.sh4re.domain.group.application.data.RemoveStudentsFromGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.group.exception.GroupNotFoundException;
import com.process.sh4re.domain.group.policy.GroupAccessPolicy;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Transactional
@RequiredArgsConstructor
public class RemoveStudentsFromGroupUseCase {
    private final GroupRepository groupRepository;
    private final UserGroupRepository userGroupRepository;
    private final GroupAccessPolicy groupAccessPolicy;
    private final StudentInfoRepository studentInfoRepository;

    public RemoveStudentsFromGroupData.Result removeStudents(Long groupId, RemoveStudentsFromGroupData.Command command) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(GroupNotFoundException::new);
        Subject subject = group.getSubject();


        // 그룹 소유자만 수정 가능
        groupAccessPolicy.assertCanModify(command.actor(), group);

        // 해당 연도의 학생 UserInfo ID 조회
        List<Long> userInfoIds = studentInfoRepository.findUserInfoIdsByUserIdsAndYear(
            command.studentIds(), 
            group.getYear()
        );

        // 이 그룹의 기존 가입 레코드를 로드하여 일치하는 가입 행을 삭제합니다
        List<UserGroup> memberships = userGroupRepository.findAllByGroup_Id(groupId);
        List<UserGroup> toDelete = memberships.stream()
            .filter(ug -> userInfoIds.contains(ug.getUserInfo().getId()))
            .collect(Collectors.toList());

        int removedCount = toDelete.size();
        if (removedCount > 0) {
            userGroupRepository.deleteAll(toDelete);
        }

        return new RemoveStudentsFromGroupData.Result(groupId, removedCount);
    }
}
