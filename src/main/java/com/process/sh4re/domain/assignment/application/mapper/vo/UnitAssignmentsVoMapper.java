package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.vo.UnitAssignmentsVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UnitAssignmentsVoMapper {
    public static UnitAssignmentsVo toVo(List<GroupAssignment> groupAssignments) {
        if (groupAssignments == null) return null;

        // Unit별로 GroupAssignment를 그룹핑
        Map<Long, List<GroupAssignment>> groupedByUnit = groupAssignments.stream()
                .filter(ga -> ga.getAssignment() != null && ga.getAssignment().getUnit() != null)
                .collect(Collectors.groupingBy(ga -> ga.getAssignment().getUnit().getId()));

        List<UnitAssignmentsVo.UnitAssignment> unitAssignments = groupedByUnit.entrySet().stream()
                .map(entry -> toUnitAssignmentVo(entry.getValue()))
                .sorted((a, b) -> Integer.compare(a.orderIndex(), b.orderIndex()))
                .toList();

        return new UnitAssignmentsVo(unitAssignments);
    }

    private static UnitAssignmentsVo.UnitAssignment toUnitAssignmentVo(List<GroupAssignment> groupAssignments) {
        if (groupAssignments == null || groupAssignments.isEmpty()) return null;

        GroupAssignment first = groupAssignments.get(0);

        return new UnitAssignmentsVo.UnitAssignment(
                first.getAssignment().getUnit().getId(),
                first.getAssignment().getUnit().getTitle(),
                first.getAssignment().getUnit().getOrderIndex(),
                toGroupAssignmentsVo(groupAssignments)
        );
    }

    private static UnitAssignmentsVo.GroupAssignmentsVo toGroupAssignmentsVo(List<GroupAssignment> groupAssignments) {
        if (groupAssignments == null) return null;

        return new UnitAssignmentsVo.GroupAssignmentsVo(
                groupAssignments.stream()
                        .map(UnitAssignmentsVoMapper::toGroupAssignmentVo)
                        .toList()
        );
    }

    private static UnitAssignmentsVo.GroupAssignmentsVo.GroupAssignment toGroupAssignmentVo(GroupAssignment groupAssignment) {
        if (groupAssignment == null) return null;

        return new UnitAssignmentsVo.GroupAssignmentsVo.GroupAssignment(
                groupAssignment.getId(),
                groupAssignment.getGroup() != null ?
                        groupAssignment.getGroup().getSubject().getId() : null,
                groupAssignment.getAssignment() != null ?
                        groupAssignment.getAssignment().getUnit().getId() : null,
                groupAssignment.getAssignment() != null ?
                        groupAssignment.getAssignment().getTitle() : null,
                groupAssignment.getAssignment() != null ?
                        groupAssignment.getAssignment().getDescription() : null,
                groupAssignment.getDeadline(),
                groupAssignment.getCreatedAt()
        );
    }
}