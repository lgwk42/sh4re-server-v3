package com.process.sh4re.domain.handout.dto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.unit.domain.Unit;

public record GetAllHandoutsResponse(
        @NotNull(message = "제출 정보 리스트는 필수 반환값입니다.")
        List<HandoutsByUnit> handouts,
        @NotNull(message = "페이지 정보는 필수 반환값입니다.")
        PageInfo pageInfo
) {
    public static GetAllHandoutsResponse from(List<Handout> handouts) {
        Map<Unit, List<Handout>> groupedByUnit = handouts.stream()
                .collect(Collectors.groupingBy(Handout::getUnit));

        List<HandoutsByUnit> handoutsPerUnit = groupedByUnit.entrySet().stream()
                .map(entry -> new HandoutsByUnit(entry.getKey(), entry.getValue()))
                .sorted(java.util.Comparator.comparing(h -> h.unit().getOrderIndex()))
                .toList();
        return new GetAllHandoutsResponse(handoutsPerUnit, null);
    }

    public static GetAllHandoutsResponse from(Page<Handout> handoutPage) {
        List<Handout> handouts = handoutPage.getContent();
        Map<Unit, List<Handout>> groupedByUnit = handouts.stream()
                .collect(Collectors.groupingBy(Handout::getUnit));

        List<HandoutsByUnit> handoutsPerUnit = groupedByUnit.entrySet().stream()
                .map(entry -> new HandoutsByUnit(entry.getKey(), entry.getValue()))
                .sorted(java.util.Comparator.comparing(h -> h.unit().getOrderIndex()))
                .toList();

        PageInfo pageInfo = new PageInfo(
                handoutPage.getNumber(),
                handoutPage.getTotalPages(),
                handoutPage.getTotalElements(),
                handoutPage.getSize(),
                handoutPage.hasNext(),
                handoutPage.hasPrevious()
        );

        return new GetAllHandoutsResponse(handoutsPerUnit, pageInfo);
    }

    public record HandoutsByUnit(
            Unit unit,
            List<Handout> handouts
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