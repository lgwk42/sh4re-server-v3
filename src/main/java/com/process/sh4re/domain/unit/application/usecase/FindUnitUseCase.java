package com.process.sh4re.domain.unit.application.usecase;

import com.process.sh4re.domain.unit.presentation.vo.UnitVo;
import com.process.sh4re.domain.unit.presentation.vo.UnitsVo;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindUnitUseCase {
    private final UnitRepository unitRepository;

    // 전체 조회
    public UnitsVo findAllUnits() {
        return UnitsVo.builder().build();
    }

    // 단일 조회
    public UnitVo findUnit(Long id) {
        return UnitVo.builder().build();
    }
}
