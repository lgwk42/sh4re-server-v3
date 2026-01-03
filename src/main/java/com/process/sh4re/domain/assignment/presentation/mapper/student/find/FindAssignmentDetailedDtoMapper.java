package com.process.sh4re.domain.assignment.presentation.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindAssignmentDetailedDto;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentDetailedDtoMapper {
    public static FindAssignmentDetailedDto.Response toResponse(FindAssignmentDetailedData.Result result) {
        return FindAssignmentDetailedDto.Response.builder()
                .id(result.id())
                .subjectId(result.subjectId())
                .unitId(result.unitId())
                .title(result.title())
                .description(result.description())
                .attachedFiles(result.attachedFiles())
                .testCases(result.testCases())
                .mySubmission(result.mySubmission())
                .deadline(result.deadline())
                .status(result.status().name())
                .build();
    }
}
