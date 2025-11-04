package com.process.sh4re.domain.assignment.dto;

import java.util.Comparator;
import java.util.stream.Collectors;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.springframework.data.domain.Page;
import com.process.sh4re.domain.assignment.domain.Assignment;

import java.util.List;

import com.process.sh4re.domain.unit.domain.Unit;

@Builder
public record GetAllAssignmentsResponse(
        @NotNull(message = "과제 리스트는 필수 반환값입니다.")
        List<AssignmentsByUnit> assignments,
        @NotNull(message = "페이지 정보는 필수 반환값입니다.")
        PageInfo pageInfo
) {
    public static GetAllAssignmentsResponse from(Page<Assignment> assignmentPage) {
        return GetAllAssignmentsResponse.builder()
                .assignments(assignmentPage.getContent()
                        .stream()
                        .collect(Collectors.groupingBy(Assignment::getUnit))
                        .entrySet().stream()
                        .map(entry -> new AssignmentsByUnit(entry.getKey(), entry.getValue()))
                        .sorted(Comparator.comparing(a -> a.unit().getOrderIndex()))
                        .toList()
                )
                .pageInfo(new PageInfo(
                        assignmentPage.getNumber(),
                        assignmentPage.getTotalPages(),
                        assignmentPage.getTotalElements(),
                        assignmentPage.getSize(),
                        assignmentPage.hasNext(),
                        assignmentPage.hasPrevious()
                        )
                )
                .build();
    }

    public record AssignmentsByUnit(
            @NotNull(message = "단원 정보는 비워둘 수 없습니다.")
            Unit unit,
            @NotNull(message = "과제 정보는 비워둘 수 없습니다.")
            List<Assignment> assignments
    ) {
    }

    public record PageInfo(
            @NotNull(message = "현재 페이지 정보는 비워둘 수 없습니다.")
            Integer currentPage,
            @NotNull(message = "총 페이지 수 정보는 비워둘 수 없습니다.")
            Integer totalPages,
            @NotNull(message = "총 요소 정보는 비워둘 수 없습니다.")
            Long totalElements,
            @NotNull(message = "페이지 크기 정보는 비워둘 수 없습니다.")
            Integer pageSize,
            @NotNull(message = "다음 페이지 유무 정보는 비워둘 수 없습니다.")
            Boolean hasNext,
            @NotNull(message = "이전 페이지 정보는 비워둘 수 없습니다.")
            Boolean hasPrevious
    ) {
    }
}