package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindUnitAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.FindUnitAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class FindUnitAssignmentDtoMapper {
    public static FindUnitAssignmentDto.Response toResponse(FindUnitAssignmentData.Result result) {
        return FindUnitAssignmentDto.Response.builder()
                .unitId(result.unitId())
                .unitName(result.unitName())
                .orderIndex(result.orderIndex())
                .assignments(FindAssignmentsShallowDtoMapper.toResponse(result.assignments()))
                .build();
    }
}
