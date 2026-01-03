package com.process.sh4re.domain.assignment.presentation.mapper.student.cancel;

import com.process.sh4re.domain.assignment.application.data.student.cancel.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.student.cancel.CancelAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class CancelAssignmentsDtoMapper {
    public static CancelAssignmentsDto.Response toResponse(CancelAssignmentsData.Result result) {
        return CancelAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
