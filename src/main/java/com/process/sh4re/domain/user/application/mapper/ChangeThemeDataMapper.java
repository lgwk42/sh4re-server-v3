package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.stereotype.Component;

@Component
public class ChangeThemeDataMapper {
    private ChangeThemeDataMapper() {}

    public static ChangeThemeData.Result toResult(User user) {
        return ChangeThemeData.Result.builder()
            .userId(user.getId())
            .theme(user.getTheme())
            .build();
    }
}
