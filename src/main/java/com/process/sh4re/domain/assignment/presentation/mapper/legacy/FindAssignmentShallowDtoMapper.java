package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindAssignmentShallowDto;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentShallowDtoMapper {
    public static FindAssignmentShallowDto.Response toResponse(FindAssignmentShallowData.Result result) {
        return FindAssignmentShallowDto.Response.builder()
                .id(result.id())
                .subjectId(result.subjectId())
                .unitId(result.unitId())
                .title(result.title())
                .description(result.description())
                .deadline(result.deadline())
                .status(result.status().name())
                .createdAt(result.createdAt())
                .build();
    }
}
