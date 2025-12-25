package com.process.sh4re.domain.user.presentation.dto;

import java.time.Instant;
import lombok.Builder;

public class GetMyProfileDto {

  @Builder
  public record Response (
      String username,
      String email,
      String name,
      Integer grade,
      Integer classNumber,
      Integer studentNumber,
      String role,
      String theme,
      SchoolResponse school,
      Instant createdAt
  ) {};

  @Builder
  public record SchoolResponse (
      Long id,
      String name,
      String code
  ) {};
}
