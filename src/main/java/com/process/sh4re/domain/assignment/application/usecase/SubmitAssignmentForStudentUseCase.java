package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.application.mapper.entity.AttachedFileMapper;
import com.process.sh4re.domain.assignment.application.mapper.entity.CodePieceMapper;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.AttachedFile;
import com.process.sh4re.domain.assignment.domain.entity.CodePiece;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.MySubmissionRepository;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SubmitAssignmentForStudentUseCase {
    private final CheckStudentPolicy checkStudentPolicy;
    private final AssignmentRepository assignmentRepository;
    private final MySubmissionRepository mySubmissionRepository;

    // 과제 제출
    public SubmitAssignmentsData.Result execute(SubmitAssignmentsData.Command command) {
        checkStudentPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);
        //TODO: 할당되었는지 확인

        List<AttachedFile> attachedFiles = AttachedFileMapper.toEntityList(command.attachedFiles());

        MySubmission mySubmission = MySubmission.builder()
                .userId(command.actor().userId())
                .assignment(assignment)
                .attachedFiles(attachedFiles)
                .build();

        List<CodePiece> codePieces = CodePieceMapper.toEntityList(command.codePieces(), mySubmission);

        mySubmission.setCodePieces(codePieces);

        mySubmissionRepository.save(mySubmission);

        return SubmitAssignmentsData.Result.builder()
                .id(mySubmission.getAssignment().getId())
                .build();
    }
}
