package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.CreateAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.CreateAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class CreateAssignmentDtoMapper {
    public static CreateAssignmentDto.Response toResponse(CreateAssignmentData.Result result) {
        return CreateAssignmentDto.Response.builder()
                .id(result.id())
                .subjectId(result.subjectId())
                .title(result.title())
                .description(result.description())
                .attachedFiles(result.attachedFiles())
                .testCases(result.testCases())
                .deadline(result.deadline())
                .unitId(result.unitId())
                .unitId(result.unitId())
                .build();
    }
}
