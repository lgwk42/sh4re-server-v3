package com.process.sh4re.domain.group.application.usecase;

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
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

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

        if (students.isEmpty()) {
                return new AddClassToGroupData.Result(List.of(), List.of());
        }

        List<Long> studentIds = students.stream().map(User::getId).collect(Collectors.toList());

        // 해당 연도의 UserInfo 조회
        List<UserInfo> userInfos = studentInfoRepository.findAllByUser_IdInAndYear(studentIds, group.getYear());
        Map<Long, UserInfo> userInfoMap = userInfos.stream()
                .collect(Collectors.toMap(ui -> ui.getUser().getId(), ui -> ui));

        List<StudentVo> addedStudents = new ArrayList<>();
        List<StudentVo> duplicatedStudents = new ArrayList<>();

        // 이 그룹의 기존 가입 레코드를 로드하고 누락된 항목을 일괄 생성합니다
        List<UserGroup> existingMemberships = userGroupRepository.findAllByGroup_Id(group.getId());
        Set<Long> existingUserInfoIds = existingMemberships.stream()
                .map(ug -> ug.getUserInfo().getId())
                .collect(Collectors.toSet());

        List<UserGroup> newMemberships = new ArrayList<>();
        for (User student : students) {
            UserInfo userInfo = userInfoMap.get(student.getId());
            if (userInfo == null) continue;

            if (existingUserInfoIds.contains(userInfo.getId())) {
                duplicatedStudents.add(StudentVo.builder().id(student.getId()).name(student.getName()).build());
                continue;
            }

            newMemberships.add(UserGroup.builder().group(group).userInfo(userInfo).build());
            addedStudents.add(StudentVo.builder().id(student.getId()).name(student.getName()).build());
            existingUserInfoIds.add(userInfo.getId());
        }

        if (!newMemberships.isEmpty()) {
                userGroupRepository.saveAll(newMemberships);
        }

        return new AddClassToGroupData.Result(addedStudents, duplicatedStudents);
    }
}
