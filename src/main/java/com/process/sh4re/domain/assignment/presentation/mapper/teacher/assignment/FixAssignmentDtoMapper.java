package com.process.sh4re.domain.assignment.presentation.mapper.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.FixAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.FixAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class FixAssignmentDtoMapper {
    public static FixAssignmentDto.Response toResponse(FixAssignmentData.Result result) {
        return FixAssignmentDto.Response.builder()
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
