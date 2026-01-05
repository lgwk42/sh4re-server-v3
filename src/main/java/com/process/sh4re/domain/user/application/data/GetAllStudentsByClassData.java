package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.user.domain.entity.User;
import java.util.List;
import lombok.Builder;

public class GetAllStudentsByClassData {

    @Builder
    public record Command(
        Integer year,
        Integer grade,
        Integer classNumber
    ) {}

    @Builder
    public record Result(
        List<User> students
    ) {}
}
