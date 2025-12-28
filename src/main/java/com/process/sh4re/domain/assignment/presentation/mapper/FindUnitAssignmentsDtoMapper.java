package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.FindUnitAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class FindUnitAssignmentsDtoMapper {
    public static FindUnitAssignmentsDto.Response toResponse(FindUnitAssignmentsData.Result result) {
        return FindUnitAssignmentsDto.Response.builder()
                .unitAssignments(
                        result.unitAssignments().stream()
                                .map(FindUnitAssignmentDtoMapper::toResponse)
                                .toList()
                )
                .build();
    }
}
