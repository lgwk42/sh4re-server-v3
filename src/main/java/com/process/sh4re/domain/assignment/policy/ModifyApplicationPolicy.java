package com.process.sh4re.domain.assignment.policy;

import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.exception.forbidden.NoAuthorityForAssignmentException;
import com.process.sh4re.domain.assignment.exception.notfound.TestCaseNotFoundException;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModifyApplicationPolicy {
    private final CheckTeacherPolicy checkTeacherPolicy;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    // 같은 유저이면 통과
    public void check(Actor actor, Long id) {
        checkTeacherPolicy.check(actor);

        User user = userRepository.findById(actor.userId())
                .orElseThrow(UserNotFoundException::new);

        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(TestCaseNotFoundException::new);

        if (!assignment.getUser().getId().equals(user.getId()))
            throw new NoAuthorityForAssignmentException();
    }
}
