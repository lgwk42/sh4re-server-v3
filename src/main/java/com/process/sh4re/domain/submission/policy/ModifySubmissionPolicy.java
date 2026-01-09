package com.process.sh4re.domain.submission.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.exception.forbidden.NoAuthorityForSubmissionException;
import com.process.sh4re.domain.submission.exception.notfound.SubmissionNotFoundException;
import com.process.sh4re.domain.submission.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModifySubmissionPolicy {
    private final CheckStudentPolicy checkStudentPolicy;
    private final SubmissionRepository submissionRepository;

    // 같은 유저이면 패스
    public void check(Actor actor, Long id) {
        checkStudentPolicy.check(actor);

        Submission submission = submissionRepository.findById(id)
                .orElseThrow(SubmissionNotFoundException::new);

        if (!submission.getUserInfo().getUser().getId().equals(actor.userId())) {
            throw new NoAuthorityForSubmissionException();
        }
    }
}
