package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import java.time.Instant;
import lombok.Builder;

public class GetMyProfileData {
    @Builder
    public record Command (
        Long userId
    ) {
    }

    @Builder
    public record Result (
        Long userId,
        String email,
        String username,
        String name,
        Integer grade,
        Integer classNumber,
        Integer studentNumber,
        Integer admissionYear,
        Role role,
        Theme theme,
        School school,
        Instant createdAt
    ) {
    }
}
