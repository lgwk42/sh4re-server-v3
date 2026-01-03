package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.student.cancel.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.domain.enums.MySubmissionStatus;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.exception.notfound.MySubmissionNotFoundException;
import com.process.sh4re.domain.assignment.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.MySubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CancelAssignmentForStudentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final MySubmissionRepository mySubmissionRepository;
    private final CheckStudentPolicy checkStudentPolicy;

    // 제출 취소
    public CancelAssignmentsData.Result cancelAssignment(CancelAssignmentsData.Command command) {
        checkStudentPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        MySubmission mySubmission = mySubmissionRepository.findByAssignmentIdAndActorId(assignment.getId(), command.actor().userId())
                .orElseThrow(MySubmissionNotFoundException::new);

        mySubmission.setStatus(MySubmissionStatus.CANCELED);

        return CancelAssignmentsData.Result.builder()
                .id(mySubmission.getAssignment().getId())
                .build();
    }
}
