package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.SubmitAssignmentsDto;

public class SubmitAssignmentsDtoMapper {
    public static SubmitAssignmentsDto.Response toResponse(SubmitAssignmentsData.Result result) {
        return SubmitAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
