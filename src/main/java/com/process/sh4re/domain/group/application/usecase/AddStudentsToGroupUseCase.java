package com.process.sh4re.domain.group.application.usecase;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.AddStudentsToGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.group.exception.GroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional
@RequiredArgsConstructor
public class AddStudentsToGroupUseCase {
    private final GroupRepository groupRepository;
    private final UserGroupRepository userGroupRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;
    private final StudentInfoRepository studentInfoRepository;

    public AddStudentsToGroupData.Result addStudents(Long groupId, AddStudentsToGroupData.Command command) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(GroupNotFoundException::new);
        Subject subject = group.getSubject();

        // 권한 체크: 교사 본인의 과목인지 확인
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 요청된 학생들의 해당 연도 UserInfo 조회
        List<Long> requestedStudentIds = command.studentIds();
        List<UserInfo> userInfos = studentInfoRepository.findAllByUser_IdInAndYear(requestedStudentIds, group.getYear());
        
        // 조회된 UserInfo들을 Map으로 변환 (User ID -> UserInfo)
        Map<Long, UserInfo> userInfoMap = userInfos.stream()
                .collect(Collectors.toMap(ui -> ui.getUser().getId(), ui -> ui));

        List<StudentVo> addedStudents = new ArrayList<>();
        List<StudentVo> duplicatedStudents = new ArrayList<>();
        List<Long> notFoundStudentIds = new ArrayList<>();

        // N+1 문제 해결: 미리 그룹에 속한 모든 UserInfo id 조회
        List<UserGroup> existingUserGroups = userGroupRepository.findAllByGroupId(group.getId());
        java.util.Set<Long> existingUserInfoIds = existingUserGroups.stream()
                .map(ug -> ug.getUserInfo().getId())
                .collect(Collectors.toSet());

        for (Long studentId : requestedStudentIds) {
            UserInfo userInfo = userInfoMap.get(studentId);

            if (userInfo == null) {
                notFoundStudentIds.add(studentId);
                continue;
            }

            // 이미 그룹에 속해있는지 확인 (in-memory)
            if (existingUserInfoIds.contains(userInfo.getId())) {
                User user = userInfo.getUser();
                duplicatedStudents.add(StudentVo.builder().id(user.getId()).name(user.getName()).build());
                continue;
            }

            // 그룹에 추가
            UserGroup userGroup = UserGroup.builder()
                    .group(group)
                    .userInfo(userInfo)
                    .build();
            userGroupRepository.save(userGroup);

            User user = userInfo.getUser();
            addedStudents.add(StudentVo.builder().id(user.getId()).name(user.getName()).build());

            // 추가된 학생은 Set에도 반영 (동일 트랜잭션 내 중복 방지)
            existingUserInfoIds.add(userInfo.getId());
        }

        return new AddStudentsToGroupData.Result(addedStudents, duplicatedStudents, notFoundStudentIds);
    }
}
