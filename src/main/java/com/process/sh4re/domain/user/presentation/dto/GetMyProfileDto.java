package com.process.sh4re.domain.user.presentation.dto;

import com.process.sh4re.domain.user.presentation.vo.SchoolResponseVo;
import java.time.Instant;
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
        Instant createdAt
    ) {
    };
}
