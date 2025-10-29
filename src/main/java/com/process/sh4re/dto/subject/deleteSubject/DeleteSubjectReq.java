package com.process.sh4re.dto.subject.deleteSubject;

import jakarta.validation.constraints.NotNull;

public record DeleteSubjectReq(
    @NotNull(message = "과목 ID는 필수 입력 값입니다.")
    Long id
) {}
