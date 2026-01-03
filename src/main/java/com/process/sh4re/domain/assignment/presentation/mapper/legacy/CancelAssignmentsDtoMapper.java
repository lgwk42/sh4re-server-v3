package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.CancelAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class CancelAssignmentsDtoMapper {
    public static CancelAssignmentsDto.Response toResponse(CancelAssignmentsData.Result result) {
        return CancelAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
