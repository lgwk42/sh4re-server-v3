package com.process.sh4re.domain.group.application.usecase;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.AddClassToGroupData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.group.exception.GroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.user.application.data.GetAllStudentsByClassData;
import com.process.sh4re.domain.user.application.usecase.GetAllStudentsByClass;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional
@RequiredArgsConstructor
public class AddClassToGroupUseCase {
    private final GroupRepository groupRepository;
    private final UserGroupRepository userGroupRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;
    private final StudentInfoRepository studentInfoRepository;
    private final GetAllStudentsByClass getAllStudentsByClass;

    public AddClassToGroupData.Result addClass(Long groupId, AddClassToGroupData.Command command) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(GroupNotFoundException::new);
        Subject subject = group.getSubject();

        // 권한 체크
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 해당 반의 모든 학생 조회 (User 목록)
        List<User> students = getAllStudentsByClass.execute(
                new GetAllStudentsByClassData.Command(command.year(), command.grade(), command.classNumber())
        ).students();

        List<Long> studentIds = students.stream().map(User::getId).collect(Collectors.toList());

        // 해당 연도의 UserInfo 조회
        List<UserInfo> userInfos = studentInfoRepository.findAllByUser_IdInAndYear(studentIds, group.getYear());
        Map<Long, UserInfo> userInfoMap = userInfos.stream()
                .collect(Collectors.toMap(ui -> ui.getUser().getId(), ui -> ui));

        List<StudentVo> addedStudents = new ArrayList<>();
        List<StudentVo> duplicatedStudents = new ArrayList<>();

        // N+1 문제 해결: 미리 그룹에 속한 모든 UserInfo id 조회
        List<UserGroup> existingUserGroups = userGroupRepository.findAllByGroupId(group.getId());
        Set<Long> existingUserInfoIds = existingUserGroups.stream()
                .map(ug -> ug.getUserInfo().getId())
                .collect(Collectors.toSet());

        for (User student : students) {
            UserInfo userInfo = userInfoMap.get(student.getId());
            // 해당 연도에 등록된 정보가 없으면 스킵 (혹은 에러처리, 여기선 스킵)
            if (userInfo == null) continue;

            // 이미 그룹에 속해있는지 확인 (in-memory)
            if (existingUserInfoIds.contains(userInfo.getId())) {
                duplicatedStudents.add(StudentVo.builder().id(student.getId()).name(student.getName()).build());
                continue;
            }

            UserGroup userGroup = UserGroup.builder()
                    .group(group)
                    .userInfo(userInfo)
                    .build();
            userGroupRepository.save(userGroup);

            addedStudents.add(StudentVo.builder().id(student.getId()).name(student.getName()).build());
            // 추가된 학생은 Set에도 반영 (동일 트랜잭션 내 중복 방지)
            existingUserInfoIds.add(userInfo.getId());
        }

        return new AddClassToGroupData.Result(addedStudents, duplicatedStudents);
    }
}
