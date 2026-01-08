package com.process.sh4re.domain.submission.application.usecase;

import com.process.sh4re.domain.submission.application.data.FindSubmissionData;
import com.process.sh4re.domain.submission.application.mapper.FindSubmissionDataMapper;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.exception.notfound.SubmissionNotFoundException;
import com.process.sh4re.domain.submission.policy.AccessSubmissionPolicy;
import com.process.sh4re.domain.submission.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindSubmissionUseCase {
    private final AccessSubmissionPolicy accessSubmissionPolicy;
    private final SubmissionRepository submissionRepository;

    public FindSubmissionData.Result execute(FindSubmissionData.Command command) {
        accessSubmissionPolicy.check(command.actor(), command.id());

        Submission submission = submissionRepository.findById(command.id())
                .orElseThrow(SubmissionNotFoundException::new);

        return FindSubmissionDataMapper.toResult(submission);
    }
}
