package com.process.sh4re.domain.submission.presentation.mapper;

import com.process.sh4re.domain.submission.application.data.SubmitAssignmentsData;
import com.process.sh4re.domain.submission.presentation.dto.SubmitAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class SubmitAssignmentsDtoMapper {
    public static SubmitAssignmentsDto.Response toResponse(SubmitAssignmentsData.Result result) {
        return SubmitAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
