package com.process.sh4re.domain.unit.application.usecase;

import com.process.sh4re.domain.unit.presentation.vo.Unit;
import com.process.sh4re.domain.unit.presentation.vo.Units;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindUnitUseCase {
    private final UnitRepository unitRepository;

    // 전체 조회
    public Units findAllUnits() {
        return Units.builder().build();
    }

    // 단일 조회
    public Unit findUnit(Long id) {
        return Unit.builder().build();
    }
}
