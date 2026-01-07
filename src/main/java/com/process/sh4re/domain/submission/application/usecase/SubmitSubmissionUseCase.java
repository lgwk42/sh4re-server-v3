package com.process.sh4re.domain.submission.application.usecase;

import com.process.sh4re.domain.assignment.exception.notfound.GroupAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import com.process.sh4re.domain.submission.application.data.SubmitSubmissionData;
import com.process.sh4re.domain.assignment.domain.entity.*;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.submission.application.mapper.SubmitSubmissionDataMapper;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.exception.notfound.UserInfoNotFoundException;
import com.process.sh4re.domain.user.repository.UserInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SubmitSubmissionUseCase {
    private final CheckStudentPolicy checkStudentPolicy;
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final UserInfoRepository userInfoRepository;

    // 과제 제출
    public SubmitSubmissionData.Result execute(SubmitSubmissionData.Command command) {
        checkStudentPolicy.check(command.actor());

        GroupAssignment groupAssignment = groupAssignmentRepository.findById(command.id())
                .orElseThrow(GroupAssignmentNotFoundException::new);

        Integer grade = groupAssignment.getGroup().getSubject().getGrade();

        UserInfo userInfo = userInfoRepository.findAllByUser_IdAndGrade(command.actor().userId(), grade)
                .orElseThrow(UserInfoNotFoundException::new);

        Submission submission = Submission.builder()
                .codePieces(command.codePieces())
                .codePile(command.codePile())
                .attachedFiles(command.attachedFiles())
                .groupAssignment(groupAssignment)
                .userInfo(userInfo)
                .build();

        return SubmitSubmissionDataMapper.toResult(submission);
    }
}
