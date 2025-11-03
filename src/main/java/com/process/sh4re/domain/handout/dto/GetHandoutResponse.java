package com.process.sh4re.domain.handout.dto;

import java.time.LocalDateTime;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.subject.domain.Subject;

public record GetHandoutResponse(
        Long id,
        String title,
        String description,
        User author,
        String fileUrl,
        Subject subject,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static GetHandoutResponse from(Handout handout, User author) {
        return new GetHandoutResponse(
                handout.getId(),
                handout.getTitle(),
                handout.getDescription(),
                author,
                handout.getFileUrl(),
                handout.getSubject(),
                handout.getCreatedAt(),
                handout.getUpdatedAt()
        );
    }
}