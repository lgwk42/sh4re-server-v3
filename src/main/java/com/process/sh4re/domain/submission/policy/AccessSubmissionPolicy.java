package com.process.sh4re.domain.submission.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.exception.forbidden.NoAuthorityForSubmissionException;
import com.process.sh4re.domain.submission.exception.notfound.SubmissionNotFoundException;
import com.process.sh4re.domain.submission.repository.SubmissionRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccessSubmissionPolicy {
    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;

    public void check(Actor actor, Long id) {
        User user = userRepository.findById(actor.userId())
                .orElseThrow(UserNotFoundException::new);

        if (user.getRole().equals(Role.TEACHER))
            return;

        Submission submission = submissionRepository.findById(id)
                .orElseThrow(SubmissionNotFoundException::new);

        if (!submission.getUserInfo().getUser().getId().equals(user.getId())) {
            throw new NoAuthorityForSubmissionException();
        }
    }
}
