package com.process.sh4re.dto.handout.getHandout;

import java.time.LocalDateTime;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.subject.domain.Subject;

public record GetHandoutRes(
    Long id,
    String title,
    String description,
    User author,
    String fileUrl,
    Subject subject,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
  public static GetHandoutRes from(Handout handout, User author) {
    return new GetHandoutRes(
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