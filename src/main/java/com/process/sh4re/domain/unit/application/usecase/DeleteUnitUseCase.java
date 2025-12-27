package com.process.sh4re.domain.unit.application.usecase;

import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteUnitUseCase {
    private final UnitRepository unitRepository;

    // 과목 제거
    public void deleteUnit(Long id) {

    }
}
