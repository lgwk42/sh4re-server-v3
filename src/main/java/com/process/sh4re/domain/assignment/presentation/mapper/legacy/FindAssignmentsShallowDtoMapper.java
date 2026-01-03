package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindAssignmentsShallowDto;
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