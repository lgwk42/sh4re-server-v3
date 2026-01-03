package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class FindUnitAssignmentsDataMapper {
    public static List<FindUnitAssignmentsData.UnitAssignment> toUnitAssignments(
            Map<Long, List<FindAssignmentShallowData.Result>> unitMap,
            List<Assignment> allAssignments
    ) {
        return unitMap.entrySet().stream()
                .map(entry -> mapUnitEntry(entry.getKey(), entry.getValue(), allAssignments))
                .toList();
    }

    private static FindUnitAssignmentsData.UnitAssignment mapUnitEntry(
            Long unitId,
            List<FindAssignmentShallowData.Result> unitAssignmentList,
            List<Assignment> allAssignments
    ) {
        // 첫 번째 과제에서 단원 이름과 orderIndex 가져오기
        Assignment firstAssignment = allAssignments.stream()
                .filter(a -> a.getUnit().getId().equals(unitId))
                .findFirst()
                .orElseThrow();

        String unitName = firstAssignment.getUnit().getTitle();
        Integer orderIndex = firstAssignment.getUnit().getOrderIndex();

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
