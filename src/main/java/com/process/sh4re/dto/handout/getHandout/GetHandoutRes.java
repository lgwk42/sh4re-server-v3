package com.process.sh4re.dto.handout.getHandout;

import java.time.LocalDateTime;
import com.process.sh4re.domain1.main.User;
import com.process.sh4re.domain1.tenant.Handout;
import com.process.sh4re.domain1.tenant.Subject;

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