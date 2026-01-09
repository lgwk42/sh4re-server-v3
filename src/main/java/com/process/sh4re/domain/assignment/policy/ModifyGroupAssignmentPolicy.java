package com.process.sh4re.domain.assignment.policy;

import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.exception.forbidden.NoAuthorityForGroupAssignmentException;
import com.process.sh4re.domain.assignment.exception.notfound.GroupAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModifyGroupAssignmentPolicy {
    private final CheckTeacherPolicy checkTeacherPolicy;
    private final GroupAssignmentRepository groupAssignmentRepository;

    public void check(Actor actor, Long id) {
        checkTeacherPolicy.check(actor);

        GroupAssignment groupAssignment = groupAssignmentRepository.findById(id)
                .orElseThrow(GroupAssignmentNotFoundException::new);

        if (!groupAssignment.getUser().getId().equals(actor.userId())) {
            throw new NoAuthorityForGroupAssignmentException();
        }
    }
}
