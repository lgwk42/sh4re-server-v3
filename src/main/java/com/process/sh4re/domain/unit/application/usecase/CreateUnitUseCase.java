package com.process.sh4re.domain.unit.application.usecase;

import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUnitUseCase {
    private final UnitRepository unitRepository;

    // 단원 생성
    public CreateUnitData.Result createUnit(CreateUnitData.Command command) {
        return CreateUnitData.Result.builder().build();
    }
}
