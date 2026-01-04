package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@Component
public class FindAssignmentShallowDataMapper {
    public static List<FindAssignmentShallowData.Result> toResultList(List<UserAssignment> userAssignments) {
        return userAssignments.stream()
                .map(FindAssignmentShallowDataMapper::toResult)
                .toList();
    }

    public static FindAssignmentShallowData.Result toResult(UserAssignment userAssignment) {
        return FindAssignmentShallowData.Result.builder()
                .id(userAssignment.getClassAssignment().getAssignment().getId())
                .subjectId(userAssignment.getClassAssignment().getAssignment().getSubject().getId())
                .unitId(userAssignment.getClassAssignment().getAssignment().getUnit().getId())
                .title(userAssignment.getClassAssignment().getAssignment().getTitle())
                .description(userAssignment.getClassAssignment().getAssignment().getDescription())
                .deadline(userAssignment.getClassAssignment().getDeadline())
                .status(userAssignment.getStatus())
                .createdAt(convertToDate(userAssignment.getClassAssignment().getAssignment().getCreatedAt()))
                .build();
    }

    private static Date convertToDate(java.time.LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return Timestamp.valueOf(localDateTime);
    }
}
