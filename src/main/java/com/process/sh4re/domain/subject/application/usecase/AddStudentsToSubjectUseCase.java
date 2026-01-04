package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.AddStudentsToSubjectData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class AddStudentsToSubjectUseCase {
    private final SubjectRepository subjectRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public AddStudentsToSubjectData.Result addStudents(Long subjectId, AddStudentsToSubjectData.Command command) {
        // Subject 조회
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(SubjectNotFoundException::new);

        // 인가 검증: 교사이면서 자신의 과목에만 학생 추가 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        // 기존 학생 ID 목록 조회
        List<Long> existingStudentIds = subject.getStudentIds();

        // 중복 제거: 새로 추가할 학생들만 필터링
        List<Long> newStudentIds = command.studentIds().stream()
                .filter(studentId -> !existingStudentIds.contains(studentId))
                .distinct()
                .collect(Collectors.toList());

        // studentIds에 추가 (students는 읽기 전용)
        existingStudentIds.addAll(newStudentIds);

        subjectRepository.save(subject);

        return AddStudentsToSubjectData.Result.builder()
                .subjectId(subjectId)
                .addedCount(newStudentIds.size())
                .build();
    }
}
