package com.process.sh4re.domain.assignment.policy;

import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.forbidden.NoAuthorityForTestCaseException;
import com.process.sh4re.domain.assignment.exception.notfound.TestCaseNotFoundException;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModifyTestCasePolicy {
    private final CheckTeacherPolicy checkTeacherPolicy;
    private final TestCaseRepository testCaseRepository;
    private final UserRepository userRepository;

    // 같은 유저이면 통과
    public void check(Actor actor, Long id) {
        checkTeacherPolicy.check(actor);

        User user = userRepository.findById(actor.userId())
                .orElseThrow(UserNotFoundException::new);

        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(TestCaseNotFoundException::new);

        if (!testCase.getAssignment().getUser().getId().equals(user.getId()))
            throw new NoAuthorityForTestCaseException();
    }
}
