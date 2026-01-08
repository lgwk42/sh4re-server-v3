package com.process.sh4re.domain.group.application.usecase;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.RemoveStudentsFromGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.exception.GroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional
@RequiredArgsConstructor
public class RemoveStudentsFromGroupUseCase {
    private final GroupRepository groupRepository;
    private final UserGroupRepository userGroupRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;
    private final StudentInfoRepository studentInfoRepository;

    public RemoveStudentsFromGroupData.Result removeStudents(Long groupId, RemoveStudentsFromGroupData.Command command) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(GroupNotFoundException::new);
        Subject subject = group.getSubject();

        // 권한 체크: 교사 본인의 과목인지 확인
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 해당 연도의 학생 UserInfo ID 조회
        List<Long> userInfoIds = studentInfoRepository.findUserInfoIdsByUserIdsAndYear(
                command.studentIds(), 
                subject.getYear()
        );

        // 각 UserInfo에 대해 UserGroup 삭제
        int removedCount = 0;
        for (Long userInfoId : userInfoIds) {
            userGroupRepository.deleteByGroupIdAndUserInfoId(groupId, userInfoId);
            removedCount++;
        }

        return new RemoveStudentsFromGroupData.Result(groupId, removedCount);
    }
}
