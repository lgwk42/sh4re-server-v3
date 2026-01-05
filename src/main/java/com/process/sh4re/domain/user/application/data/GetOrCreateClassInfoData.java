package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import lombok.Builder;

public class GetOrCreateClassInfoData {

    @Builder
    public record Command(
        Integer year,
        Integer grade,
        Integer classNumber
    ) {}

    @Builder
    public record Result(
        ClassInfo classInfo
    ) {}
}
