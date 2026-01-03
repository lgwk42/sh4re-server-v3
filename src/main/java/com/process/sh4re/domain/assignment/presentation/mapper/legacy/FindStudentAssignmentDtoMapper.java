package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FindStudentAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindStudentAssignmentDto;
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
