package com.process.sh4re.domain.user.presentation.dto;

import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

public class ChangeThemeDto {
    public record Request (
        @NotBlank(message = "theme은 필수 입력 값입니다.")
        Theme theme
    ) {
        public ChangeThemeData.Command toCommand(Long userId) {
            return ChangeThemeData.Command.builder()
                .userId(userId)
                .theme(theme)
                .build();
        }
    };

    @Builder
    public record Response (
        String theme
    ) {
    }
}
