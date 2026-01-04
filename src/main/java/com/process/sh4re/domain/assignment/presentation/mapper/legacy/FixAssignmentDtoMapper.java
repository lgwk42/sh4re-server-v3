package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FixAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FixAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class FixAssignmentDtoMapper {
    public static FixAssignmentDto.Response toResponse(FixAssignmentData.Result result) {
        return FixAssignmentDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .description(result.description())
                .unitId(result.unitId())
                .attachedFiles(result.attachedFiles())
                .testCases(result.testCases())
                .build();
    }
}
