package com.process.sh4re.dto.subject.getAllSubjects;

import java.util.List;
import com.process.sh4re.domain.subject.domain.Subject;

public record GetAllSubjectsRes(
    List<Subject> subjects
) {}
