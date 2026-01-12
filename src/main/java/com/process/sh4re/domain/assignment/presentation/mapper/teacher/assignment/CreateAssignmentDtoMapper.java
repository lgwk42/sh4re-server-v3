package com.process.sh4re.domain.assignment.presentation.mapper.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.CreateAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.CreateAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class CreateAssignmentDtoMapper {
    public static CreateAssignmentDto.Response toResponse(CreateAssignmentData.Result result) {
        return CreateAssignmentDto.Response.builder()
                .id(result.id())
                .subjectId(result.subjectId())
                .title(result.title())
                .description(result.description())
                .inputDescription(result.inputDescription())
                .outputDescription(result.outputDescription())
                .attachedFiles(result.attachedFiles())
                .testCases(result.testCases())
                .deadline(result.deadline())
                .unitId(result.unitId())
                .unitId(result.unitId())
                .build();
    }
}
