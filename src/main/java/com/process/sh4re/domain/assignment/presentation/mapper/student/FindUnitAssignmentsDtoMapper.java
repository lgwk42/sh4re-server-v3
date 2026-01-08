package com.process.sh4re.domain.assignment.presentation.mapper.student;

import com.process.sh4re.domain.assignment.application.data.student.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.presentation.dto.student.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.FindAssignmentsShallowDtoMapper;
import org.springframework.stereotype.Component;

@Component
public class FindUnitAssignmentsDtoMapper {
    public static FindUnitAssignmentsDto.Response toResponse(FindUnitAssignmentsData.Result result) {
        return FindUnitAssignmentsDto.Response.builder()
                .unitAssignments(result.unitAssignments())
                .build();
    }
}
