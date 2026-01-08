package com.process.sh4re.domain.assignment.application.usecase.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.FixAssignmentData;
import com.process.sh4re.domain.assignment.application.mapper.teacher.assignment.FixAssignmentDataMapper;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.policy.ModifyAssignmentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.unit.exception.UnitNotFoundException;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Transactional
public class FixAssignmentForTeacherUseCase {
    private final AssignmentRepository assignmentRepository;
    private final ModifyAssignmentPolicy modifyAssignmentPolicy;
    private final UserRepository userRepository;
    private final UnitRepository unitRepository;
    private final TestCaseRepository testCaseRepository;

    // 과제 수정
    public FixAssignmentData.Result execute(FixAssignmentData.Command command) {
        modifyAssignmentPolicy.check(command.actor(), command.assignmentId());

        User user = userRepository.findById(command.actor().userId())
                .orElseThrow(UserNotFoundException::new);

        Unit unit = unitRepository.findById(command.unitId())
                .orElseThrow(UnitNotFoundException::new);

        Assignment assignment = assignmentRepository.findById(command.assignmentId())
                .orElseThrow(AssignmentNotFoundException::new);

        // Assignment 정보 수정
        assignment.setTitle(command.title());
        assignment.setDescription(command.description());
        assignment.setInputDescription(command.inputDescription());
        assignment.setOutputDescription(command.outputDescription());
        assignment.setDeadline(command.deadline());
        assignment.setAttachedFiles(command.attachedFiles());
        assignment.setUser(user);
        assignment.setUnit(unit);

        assignmentRepository.save(assignment);

        // TestCase 수정 처리
        List<TestCase> savedTestCases = List.of();

        if (command.testCases() != null &&
                command.testCases().testCases() != null &&
                !command.testCases().testCases().isEmpty()) {

            // 기존 테스트 케이스 조회
            List<TestCase> existingTestCases = testCaseRepository.findAllByAssignment_Id(assignment.getId());
            Map<Long, TestCase> existingTestCaseMap = existingTestCases.stream()
                    .collect(Collectors.toMap(TestCase::getId, tc -> tc));

            // 요청된 테스트 케이스를 ID 유무로 분류 (수정 vs 신규)
            Map<Boolean, List<TestCasesVo.TestCase>> partitionedTestCases = command.testCases().testCases().stream()
                    .collect(Collectors.partitioningBy(tc -> tc.id() != null && existingTestCaseMap.containsKey(tc.id())));

            List<TestCasesVo.TestCase> toUpdate = partitionedTestCases.get(true);
            List<TestCasesVo.TestCase> toCreate = partitionedTestCases.get(false);

            // 기존 테스트 케이스 수정
            if (toUpdate != null && !toUpdate.isEmpty()) {
                List<TestCase> finalSavedTestCases = savedTestCases;
                toUpdate.forEach(testCaseVo -> {
                    TestCase existingTestCase = existingTestCaseMap.get(testCaseVo.id());
                    existingTestCase.setInput(testCaseVo.input());
                    existingTestCase.setOutput(testCaseVo.output());
                    existingTestCase.setIsPublic(testCaseVo.isPublic());
                    finalSavedTestCases.add(existingTestCase);
                });
            }

            // 새 테스트 케이스 추가
            if (toCreate != null && !toCreate.isEmpty()) {
                List<TestCase> newTestCases = toCreate.stream()
                        .map(testCaseVo -> TestCase.builder()
                                .input(testCaseVo.input())
                                .output(testCaseVo.output())
                                .isPublic(testCaseVo.isPublic())
                                .assignment(assignment)
                                .build())
                        .toList();
                savedTestCases.addAll(newTestCases);
            }

            // 일괄 저장
            savedTestCases = testCaseRepository.saveAll(savedTestCases);
        } else {
            savedTestCases = new ArrayList<>();
        }

        return FixAssignmentDataMapper.toResult(assignment, savedTestCases);
    }
}