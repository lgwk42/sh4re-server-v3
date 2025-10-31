package com.process.sh4re.dto.handout.getAllHandouts;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.unit.domain.Unit;

public record GetAllHandoutsRes(
    List<HandoutsByUnit> handouts,
    PageInfo pageInfo
) {
  public static GetAllHandoutsRes from(List<Handout> handouts) {
    Map<Unit, List<Handout>> groupedByUnit = handouts.stream()
        .collect(Collectors.groupingBy(Handout::getUnit));

    List<HandoutsByUnit> handoutsPerUnit = groupedByUnit.entrySet().stream()
        .map(entry -> new HandoutsByUnit(entry.getKey(), entry.getValue()))
        .sorted(java.util.Comparator.comparing(h -> h.unit().getOrderIndex()))
        .toList();
    return new GetAllHandoutsRes(handoutsPerUnit, null);
  }
  
  public static GetAllHandoutsRes from(Page<Handout> handoutPage) {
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
    
    return new GetAllHandoutsRes(handoutsPerUnit, pageInfo);
  }

  public record HandoutsByUnit(
      Unit unit,
      List<Handout> handouts
  ) {}
  
  public record PageInfo(
      int currentPage,
      int totalPages,
      long totalElements,
      int pageSize,
      boolean hasNext,
      boolean hasPrevious
  ) {}
}