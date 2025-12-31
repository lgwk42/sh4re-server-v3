package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindStudentAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.FindStudentAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class FindStudentAssignmentDtoMapper {
    public static FindStudentAssignmentDto.Response toResponse(FindStudentAssignmentData.Result result) {
        return FindStudentAssignmentDto.Response.builder()
                .codePile(result.codePile())
                .attachedFiles(result.attachedFiles())
                .build();
    }
}
