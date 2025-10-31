package com.process.sh4re.dto.subject.getAllSubjects;

import java.util.List;
import com.process.sh4re.domain1.tenant.Subject;

public record GetAllSubjectsRes(
    List<Subject> subjects
) {}
