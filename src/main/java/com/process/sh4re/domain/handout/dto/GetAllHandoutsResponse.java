package com.process.sh4re.domain.handout.dto;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.springframework.data.domain.Page;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.unit.domain.Unit;

@Builder
public record GetAllHandoutsResponse(
        @NotNull(message = "제출 정보 리스트는 필수 반환값입니다.")
        List<HandoutsByUnit> handouts,
        @NotNull(message = "페이지 정보는 필수 반환값입니다.")
        PageInfo pageInfo
) {
    public static GetAllHandoutsResponse from(List<Handout> handouts) {
        return GetAllHandoutsResponse.builder()
                .handouts(handouts.stream()
                        .collect(Collectors.groupingBy(Handout::getUnit))
                        .entrySet().stream()
                        .map(entry -> new HandoutsByUnit(entry.getKey(), entry.getValue()))
                        .sorted(Comparator.comparing(h -> h.unit().getOrderIndex()))
                        .toList())
                .pageInfo(null)
                .build();
    }

    public static GetAllHandoutsResponse from(Page<Handout> handoutPage) {
        return GetAllHandoutsResponse.builder()
                .handouts(handoutPage.getContent()
                        .stream()
                        .collect(Collectors.groupingBy(Handout::getUnit))
                        .entrySet().stream()
                        .map(entry -> new HandoutsByUnit(entry.getKey(), entry.getValue()))
                        .sorted(Comparator.comparing(h -> h.unit().getOrderIndex()))
                        .toList()
                )
                .pageInfo(PageInfo.from(handoutPage))
                .build();
    }

    @Builder
    public record HandoutsByUnit(
            Unit unit,
            List<Handout> handouts
    ) {
        public static HandoutsByUnit from(Unit unit, List<Handout> handouts) {
            return HandoutsByUnit.builder()
                    .unit(unit)
                    .handouts(handouts)
                    .build();
        }
    }

    @Builder
    public record PageInfo(
            Integer currentPage,
            Integer totalPages,
            Long totalElements,
            Integer pageSize,
            Boolean hasNext,
            Boolean hasPrevious
    ) {
        public static PageInfo from(Page<Handout> handoutPage) {
            return PageInfo.builder()
                    .currentPage(handoutPage.getNumber())
                    .totalElements(handoutPage.getTotalElements())
                    .totalPages(handoutPage.getTotalPages())
                    .pageSize(handoutPage.getSize())
                    .hasNext(handoutPage.hasNext())
                    .hasPrevious(handoutPage.hasPrevious())
                    .build();
        }
    }
}