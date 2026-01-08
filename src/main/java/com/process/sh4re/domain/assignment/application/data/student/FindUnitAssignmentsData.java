package com.process.sh4re.domain.assignment.application.data.student;

import com.process.sh4re.domain.assignment.vo.UnitAssignmentVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.util.List;

public class FindUnitAssignmentsData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            List<UnitAssignmentVo> unitAssignments
    ) {
    }
}
