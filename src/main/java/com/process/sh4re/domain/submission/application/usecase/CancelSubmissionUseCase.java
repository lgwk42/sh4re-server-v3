package com.process.sh4re.domain.submission.application.usecase;

import com.process.sh4re.domain.submission.application.data.CancelSubmissionData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.submission.application.mapper.CancelSubmissionDataMapper;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.domain.enums.SubmissionStatus;
import com.process.sh4re.domain.submission.exception.notfound.SubmissionNotFoundException;
import com.process.sh4re.domain.submission.policy.ModifySubmissionPolicy;
import com.process.sh4re.domain.submission.repository.SubmissionRepository;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class CancelSubmissionUseCase {
    private final ModifySubmissionPolicy modifySubmissionPolicy;
    private final SubmissionRepository submissionRepository;

    // 제출 취소
    public CancelSubmissionData.Result execute(CancelSubmissionData.Command command) {
        modifySubmissionPolicy.check(command.actor(), command.id());

        Submission submission = submissionRepository.findById(command.id())
                .orElseThrow(SubmissionNotFoundException::new);

        submission.setStatus(SubmissionStatus.CANCELED);

        submissionRepository.save(submission);

        return CancelSubmissionDataMapper.toResult(submission);
    }
}
