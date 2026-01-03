package com.process.sh4re.domain.assignment.presentation.mapper.student.submit;

import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.student.submit.SubmitAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class SubmitAssignmentsDtoMapper {
    public static SubmitAssignmentsDto.Response toResponse(SubmitAssignmentsData.Result result) {
        return SubmitAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
