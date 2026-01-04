package com.process.sh4re.domain.user.presentation.dto;

import com.process.sh4re.domain.user.vo.SchoolResponseVo;
import java.time.LocalDateTime;
import lombok.Builder;

public class GetMyProfileDto {
    @Builder
    public record Response (
        Long id,
        String username,
        String email,
        String name,
        Integer grade,
        Integer classNumber,
        Integer studentNumber,
        String role,
        String theme,
        SchoolResponseVo school,
        LocalDateTime createdAt
    ) {
    };
}
