package com.process.sh4re.domain.submission.presentation.mapper;

import com.process.sh4re.domain.submission.application.data.CancelAssignmentsData;
import com.process.sh4re.domain.submission.presentation.dto.CancelAssignmentsDto;
import org.springframework.stereotype.Component;

@Component
public class CancelAssignmentsDtoMapper {
    public static CancelAssignmentsDto.Response toResponse(CancelAssignmentsData.Result result) {
        return CancelAssignmentsDto.Response.builder()
                .id(result.id())
                .build();
    }
}
