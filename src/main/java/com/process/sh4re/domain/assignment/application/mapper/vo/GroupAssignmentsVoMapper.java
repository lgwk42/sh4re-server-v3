package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.vo.GroupAssignmentsVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GroupAssignmentsVoMapper {
    public static GroupAssignmentsVo toVo(List<GroupAssignment> groupAssignments) {
        if (groupAssignments == null) return null;

        return new GroupAssignmentsVo(
                groupAssignments.stream()
                        .map(GroupAssignmentsVoMapper::toGroupAssignmentVo)
                        .toList()
        );
    }

    private static GroupAssignmentsVo.GroupAssignment toGroupAssignmentVo(GroupAssignment groupAssignment) {
        if (groupAssignment == null) return null;

        return new GroupAssignmentsVo.GroupAssignment(
                groupAssignment.getId(),
                groupAssignment.getAssignment() != null ?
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