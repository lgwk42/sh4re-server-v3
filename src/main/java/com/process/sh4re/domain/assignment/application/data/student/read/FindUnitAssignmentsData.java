package com.process.sh4re.domain.assignment.application.data.student.read;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.util.List;

public class FindUnitAssignmentsData {

    @Builder
    public record Command(
            Long id,
            Actor actor
    ) {
    }

    @Builder
    public record UnitAssignment(
            Long unitId,
            String unitName,
            Integer orderIndex,
            FindAssignmentsShallowData.Result assignments
    ) {
    }

    @Builder
    public record Result(
            List<UnitAssignment> unitAssignments
    ) {
    }
}
