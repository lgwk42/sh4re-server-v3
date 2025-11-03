package com.process.sh4re.domain.assignment.dto;

import java.util.Map;
import java.util.stream.Collectors;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import com.process.sh4re.domain.assignment.domain.Assignment;

import java.util.List;

import com.process.sh4re.domain.unit.domain.Unit;

public record GetAllAssignmentsResponse(
        @NotNull(message = "과제 리스트는 필수 반환값입니다.")
        List<AssignmentsByUnit> assignments,
        @NotNull(message = "페이지 정보는 필수 반환값입니다.")
        PageInfo pageInfo
) {
    public static GetAllAssignmentsResponse from(List<Assignment> assignments) {
        Map<Unit, List<Assignment>> groupedByUnit = assignments.stream()
                .collect(Collectors.groupingBy(Assignment::getUnit));

        List<AssignmentsByUnit> assignmentsPerUnit = groupedByUnit.entrySet().stream()
                .map(entry -> new AssignmentsByUnit(entry.getKey(), entry.getValue()))
                .sorted(java.util.Comparator.comparing(a -> a.unit().getOrderIndex()))
                .toList();
        return new GetAllAssignmentsResponse(assignmentsPerUnit, null);
    }

    public static GetAllAssignmentsResponse from(Page<Assignment> assignmentPage) {
        List<Assignment> assignments = assignmentPage.getContent();
        Map<Unit, List<Assignment>> groupedByUnit = assignments.stream()
                .collect(Collectors.groupingBy(Assignment::getUnit));

        List<AssignmentsByUnit> assignmentsPerUnit = groupedByUnit.entrySet().stream()
                .map(entry -> new AssignmentsByUnit(entry.getKey(), entry.getValue()))
                .sorted(java.util.Comparator.comparing(a -> a.unit().getOrderIndex()))
                .toList();

        PageInfo pageInfo = new PageInfo(
                assignmentPage.getNumber(),
                assignmentPage.getTotalPages(),
                assignmentPage.getTotalElements(),
                assignmentPage.getSize(),
                assignmentPage.hasNext(),
                assignmentPage.hasPrevious()
        );

        return new GetAllAssignmentsResponse(assignmentsPerUnit, pageInfo);
    }

    public record AssignmentsByUnit(
            Unit unit,
            List<Assignment> assignments
    ) {
    }

    public record PageInfo(
            int currentPage,
            int totalPages,
            long totalElements,
            int pageSize,
            boolean hasNext,
            boolean hasPrevious
    ) {
    }
}