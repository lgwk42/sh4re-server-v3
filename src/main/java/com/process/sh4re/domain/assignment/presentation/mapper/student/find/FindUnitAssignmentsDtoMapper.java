package com.process.sh4re.domain.assignment.presentation.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.FindAssignmentsShallowDtoMapper;
import org.springframework.stereotype.Component;

@Component
public class FindUnitAssignmentsDtoMapper {
    public static FindUnitAssignmentsDto.Response toResponse(FindUnitAssignmentsData.Result result) {
        return FindUnitAssignmentsDto.Response.builder()
                .unitAssignments(
                        result.unitAssignments().stream()
                                .map(FindUnitAssignmentsDtoMapper::toUnitAssignment)
                                .toList()
                )
                .build();
    }

    private static FindUnitAssignmentsDto.UnitAssignment toUnitAssignment(
            FindUnitAssignmentsData.UnitAssignment unitAssignmentData
    ) {
        return FindUnitAssignmentsDto.UnitAssignment.builder()
                .unitId(unitAssignmentData.unitId())
                .unitName(unitAssignmentData.unitName())
                .orderIndex(unitAssignmentData.orderIndex())
                .assignments(
                        FindAssignmentsShallowDtoMapper.toResponse(unitAssignmentData.assignments())
                )
                .build();
    }
}
