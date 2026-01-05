package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.mapper.GetCurrentClassPlacementDataMapper;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.exception.ClassPlacementNotFoundException;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCurrentClassPlacementUseCase {

    private final ClassPlacementRepository classPlacementRepository;

    public GetCurrentClassPlacementData.Result execute(GetCurrentClassPlacementData.Command command) {
        List<ClassPlacement> classPlacementList = classPlacementRepository.findAllByUserId(command.actor().userId());
        ClassPlacement classPlacement = classPlacementList.stream()
            .filter(cp -> cp.getYear() == LocalDateTime.now().getYear())
            .findAny().orElseThrow(ClassPlacementNotFoundException::new);

        return GetCurrentClassPlacementDataMapper.toResult(classPlacement);
    }
}
