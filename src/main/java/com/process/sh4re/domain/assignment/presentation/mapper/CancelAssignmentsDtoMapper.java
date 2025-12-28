package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.CancelAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class CancelAssignmentsDtoMapper {
    public static CancelAssignmentsDto.Response toResponse(CancelAssignmentsData.Result result) {
        return CancelAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
