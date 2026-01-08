package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.vo.UnitAssignmentVo;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UnitAssignmentsVoMapper {
    public static List<UnitAssignmentVo> toVoList(List<GroupAssignment> groupAssignments) {
        if (groupAssignments == null || groupAssignments.isEmpty()) {
            return List.of();
        }

        // Unit별로 GroupAssignment를 그룹핑
        Map<Long, List<GroupAssignment>> groupedByUnit = groupAssignments.stream()
                .filter(ga -> ga.getAssignment() != null && ga.getAssignment().getUnit() != null)
                .collect(Collectors.groupingBy(ga -> ga.getAssignment().getUnit().getId()));

        return groupedByUnit.entrySet().stream()
                .map(entry -> {
                    List<GroupAssignment> gas = entry.getValue();
                    if (gas.isEmpty()) return null;

                    Unit unit = gas.get(0).getAssignment().getUnit();
                    return toUnitAssignmentVo(unit, gas);
                })
                .filter(ua -> ua != null)
                .sorted((a, b) -> Integer.compare(
                        a.unitAssignment().orderIndex(),
                        b.unitAssignment().orderIndex()
                ))
                .toList();
    }

    private static UnitAssignmentVo toUnitAssignmentVo(
            Unit unit,
            List<GroupAssignment> groupAssignments
    ) {
        if (unit == null || groupAssignments == null || groupAssignments.isEmpty()) {
            return null;
        }

        UnitAssignmentVo.UnitAssignmentResponseVo unitAssignmentResponseVo =
                new UnitAssignmentVo.UnitAssignmentResponseVo(
                        unit.getId(),
                        unit.getTitle(),
                        unit.getOrderIndex(),
                        groupAssignments.stream()
                                .map(UnitAssignmentsVoMapper::toGroupAssignmentVo)
                                .toList()
                );

        return new UnitAssignmentVo(unitAssignmentResponseVo);
    }

    private static UnitAssignmentVo.GroupAssignmentVo toGroupAssignmentVo(
            GroupAssignment groupAssignment
    ) {
        if (groupAssignment == null) return null;

        Assignment assignment = groupAssignment.getAssignment();
        Unit unit = assignment != null ? assignment.getUnit() : null;
        Long subjectId = unit != null && unit.getSubject() != null ?
                unit.getSubject().getId() : null;

        return new UnitAssignmentVo.GroupAssignmentVo(
                groupAssignment.getId(),
                subjectId,
                unit != null ? unit.getId() : null,
                assignment != null ? assignment.getTitle() : null,
                assignment != null ? assignment.getDescription() : null,
                groupAssignment.getDeadline(),
                groupAssignment.getCreatedAt()
        );
    }
}