package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentShallowDataMapper {
    public static FindAssignmentShallowData.Result toShallow(Assignment assignment) {
        return FindAssignmentShallowData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getSubject().getId())
                .unitId(assignment.getUnit().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                //TODO: 유저의 고유 데드라인으로 수정
                .deadline(assignment.getDefaultDeadline())
                .status(assignment.getStatus())
                .build();
    }
}
