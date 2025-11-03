package com.process.sh4re.domain.handout.dto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.unit.domain.Unit;

public record GetAllHandoutsResponse(
        List<HandoutsByUnit> handouts,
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