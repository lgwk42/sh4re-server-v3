package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.presentation.dto.FindAssignmentsShallowDto;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentsShallowDtoMapper {
    public static FindAssignmentsShallowDto.Response toResponse(FindAssignmentsShallowData.Result result) {
        return FindAssignmentsShallowDto.Response.builder()
                .assignments(
                        result.assignments().stream()
                                .map(FindAssignmentShallowDtoMapper::toResponse)
                                .toList()
                )
                .build();
    }
}