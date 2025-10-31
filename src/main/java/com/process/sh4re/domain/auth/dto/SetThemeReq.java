package com.process.sh4re.domain.auth.dto;

import jakarta.validation.constraints.NotNull;
import com.process.sh4re.domain.auth.domain.Theme;
import com.process.sh4re.validation.annotation.ValidEnum;

public record SetThemeReq(
    @NotNull(message = "테마 이름은 필수 입력 값입니다.")
    @ValidEnum(enumClass = Theme.class)
    String themeName
) {
    public Theme getThemeEnum() {
        return Theme.valueOf(themeName.toUpperCase());
    }
}
