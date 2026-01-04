package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.AddClassToSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Transactional(transactionManager = "tenantTransactionManager", rollbackFor = Exception.class)
@RequiredArgsConstructor
public class AddClassToSubjectUseCase {
    private final SubjectRepository subjectRepository;
    private final ClassPlacementRepository classPlacementRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;
    private final UserRepository userRepository;

    public AddClassToSubjectData.Result addClass(Long subjectId, AddClassToSubjectData.Command command) {
        // Subject 조회
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(SubjectNotFoundException::new);

        // 인가 검증: 교사이면서 자신의 과목에만 학생 추가 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 해당 반의 모든 학생 조회
        List<ClassPlacement> classStudents = classPlacementRepository
                .findAllByYearAndGradeAndClassNumber(command.year(), command.grade(), command.classNumber());

        // 학생 ID 추출
        List<Long> classStudentIds = classStudents.stream()
                .map(ClassPlacement::getUserId)
                .collect(Collectors.toList());

        // 학생 엔티티 일괄 조회
        List<User> students = userRepository.findAllById(classStudentIds);
        Map<Long, User> studentMap = students.stream()
                .collect(Collectors.toMap(User::getId, user -> user));

        // 학생 추가 및 분류
        List<User> addedStudents = new ArrayList<>();
        List<User> duplicatedStudents = new ArrayList<>();

        for (Long studentId : classStudentIds) {
            User student = studentMap.get(studentId);
            if (student == null) {
                continue; // 존재하지 않는 학생 ID 무시
            }

            if (subject.addStudent(studentId)) {
                addedStudents.add(student);
            } else {
                duplicatedStudents.add(student);
            }
        }

        subjectRepository.save(subject);

        return AddClassToSubjectData.Result.builder()
                .subjectId(subjectId)
                .addedCount(addedStudents.size())
                .addedStudentIds(convertToStudentVos(addedStudents))
                .duplicatedCount(duplicatedStudents.size())
                .duplicatedStudentIds(convertToStudentVos(duplicatedStudents))
                .build();
    }

    private List<StudentVo> convertToStudentVos(List<User> users) {
        return users.stream()
                .map(user -> StudentVo.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .profileUrl(null) // User 엔티티에 profileUrl 필드가 없으므로 null
                        .build())
                .collect(Collectors.toList());
    }
}
