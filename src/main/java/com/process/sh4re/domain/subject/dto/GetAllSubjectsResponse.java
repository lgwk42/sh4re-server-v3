package com.process.sh4re.domain.subject.dto;

import java.util.List;

import com.process.sh4re.domain.subject.domain.Subject;

public record GetAllSubjectsResponse(
        List<Subject> subjects
) {
}
