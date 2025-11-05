package com.process.sh4re.domain.subject.dto;

import java.util.List;

import com.process.sh4re.domain.subject.domain.Subject;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAllSubjectsResponse(
        @NotNull(message = "과목 정보는 필수 반환값입니다.")
        List<Subject> subjects
) {
        public static GetAllSubjectsResponse from(List<Subject> subjects) {
                return GetAllSubjectsResponse.builder()
                        .subjects(subjects)
                        .build();
        }
}
