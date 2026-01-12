package com.process.sh4re.domain.assignment.presentation.dto.student;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindAssignmentsShallowDto;
import com.process.sh4re.domain.assignment.vo.UnitAssignmentVo;
import lombok.Builder;

import java.util.List;

public class FindUnitAssignmentsDto {

    @Builder
    public record UnitAssignment(
            @JsonProperty("unit_id")
            Long unitId,
            @JsonProperty("unit_name")
            String unitName,
            @JsonProperty("order_index")
            Integer orderIndex,
            FindAssignmentsShallowDto.Response assignments
    ) {
    }

    @Builder
    public record Response(
            @JsonProperty("unit_assignments")
            List<UnitAssignmentVo> unitAssignments
    ) {
    }
}
