package com.process.sh4re.domain.user.presentation.mapper;

import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;
import org.springframework.stereotype.Component;

@Component
public class ChangeThemeDtoMapper {
    private ChangeThemeDtoMapper() {}

    public static ChangeThemeDto.Response toResponse(ChangeThemeData.Result result) {
        return ChangeThemeDto.Response.builder()
            .theme(result.theme().name())
            .build();
    }
}
