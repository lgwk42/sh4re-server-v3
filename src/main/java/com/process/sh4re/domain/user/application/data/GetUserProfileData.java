package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.user.domain.enums.Role;
import java.time.LocalDateTime;
import lombok.Builder;

public class GetUserProfileData {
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
        Role role,
        Integer grade,
        Integer classNumber,
        Integer studentNumber,
        School school,
        Integer admissionYear,
        LocalDateTime createdAt
    ) {
    }
}
