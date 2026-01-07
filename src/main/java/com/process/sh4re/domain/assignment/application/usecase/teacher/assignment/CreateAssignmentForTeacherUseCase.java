package com.process.sh4re.domain.assignment.application.usecase.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.CreateAssignmentData;
import com.process.sh4re.domain.assignment.application.mapper.vo.TestCasesVoMapper;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.unit.exception.UnitNotFoundException;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CreateAssignmentForTeacherUseCase {
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final CheckTeacherPolicy checkTeacherPolicy;
    private final UnitRepository unitRepository;
    private final TestCaseRepository testCaseRepository;

    // 과제 생성
    public CreateAssignmentData.Result execute(CreateAssignmentData.Command command) {
        checkTeacherPolicy.check(command.actor());

        User user = userRepository.findById(command.actor().userId())
                .orElseThrow(UserNotFoundException::new);

        Unit unit = unitRepository.findById(command.unitId())
                .orElseThrow(UnitNotFoundException::new);

        Assignment assignment = Assignment.builder()
                .title(command.title())
                .description(command.description())
                .inputDescription(command.inputDescription())
                .outputDescription(command.outputDescription())
                .defaultDeadline(command.deadline())
                .authorId(user.getId())
                .attachedFiles(command.attachedFiles())
                .subject(unit.getSubject())
                .unit(unit)
                .build();

        assignmentRepository.save(assignment);

        List<TestCase> savedTestCases = new ArrayList<>();
        if (command.testCases() != null && command.testCases().testCases() != null) {
            List<TestCase> testCases = command.testCases().testCases().stream()
                    .map(testCaseVo -> TestCase.builder()
                            .input(testCaseVo.input())
                            .output(testCaseVo.output())
                            .isPublic(testCaseVo.isPublic())
                            .assignment(assignment)
                            .build())
                    .toList();

            savedTestCases = testCaseRepository.saveAll(testCases);
        }

        return CreateAssignmentData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getSubject().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .attachedFiles(assignment.getAttachedFiles())
                .testCases(TestCasesVoMapper.toVo(savedTestCases))
                .deadline(assignment.getDefaultDeadline())
                .unitId(assignment.getUnit().getId())
                .build();
    }
}
