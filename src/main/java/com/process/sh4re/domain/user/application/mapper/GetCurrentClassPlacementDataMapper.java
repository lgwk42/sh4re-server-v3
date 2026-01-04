package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;

public class GetCurrentClassPlacementDataMapper {

    private GetCurrentClassPlacementDataMapper() {}

    public static GetCurrentClassPlacementData.Result toResult(ClassPlacement classPlacement) {
        return GetCurrentClassPlacementData.Result.builder()
            .userId(classPlacement.getUserId())
            .classPlacement(classPlacement)
            .build();
    }
}
