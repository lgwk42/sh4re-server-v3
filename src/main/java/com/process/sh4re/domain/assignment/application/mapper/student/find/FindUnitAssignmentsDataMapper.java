package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class FindUnitAssignmentsDataMapper {
    public static List<FindUnitAssignmentsData.UnitAssignment> toUnitAssignments(
            Map<Long, List<FindAssignmentShallowData.Result>> unitMap,
            List<UserAssignment> allUserAssignments
    ) {
        return unitMap.entrySet().stream()
                .map(entry -> mapUnitEntry(entry.getKey(), entry.getValue(), allUserAssignments))
                .toList();
    }

    private static FindUnitAssignmentsData.UnitAssignment mapUnitEntry(
            Long unitId,
            List<FindAssignmentShallowData.Result> unitAssignmentList,
            List<UserAssignment> allUserAssignments
    ) {
        // 첫 번째 UserAssignment에서 단원 이름과 orderIndex 가져오기
        UserAssignment firstUserAssignment = allUserAssignments.stream()
                .filter(ua -> ua.getClassAssignment().getAssignment().getUnit().getId().equals(unitId))
                .findFirst()
                .orElseThrow();

        String unitName = firstUserAssignment.getClassAssignment().getAssignment().getUnit().getTitle();
        Integer orderIndex = firstUserAssignment.getClassAssignment().getAssignment().getUnit().getOrderIndex();

        // FindAssignmentsShallowData.Result 생성
        FindAssignmentsShallowData.Result assignmentsResult = FindAssignmentsShallowData.Result.builder()
                .assignments(unitAssignmentList)
                .build();

        // 단원 DTO 생성
        return FindUnitAssignmentsData.UnitAssignment.builder()
                .unitId(unitId)
                .unitName(unitName)
                .orderIndex(orderIndex)
                .assignments(assignmentsResult)
                .build();
    }
}