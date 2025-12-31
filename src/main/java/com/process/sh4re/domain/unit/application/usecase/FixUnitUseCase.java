package com.process.sh4re.domain.unit.application.usecase;

import com.process.sh4re.domain.unit.application.data.FixUnitData;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixUnitUseCase {
    private final UnitRepository unitRepository;

    // 단원 수정
    public FixUnitData.Result fixUnit(Long id, FixUnitData.Command command) {
        return FixUnitData.Result.builder().build();
    }
}
