package com.process.sh4re.domain.user.presentation.dto;

import com.process.sh4re.domain.user.presentation.vo.ManagedStudentVo;
import java.util.List;
import lombok.Builder;

public class GetAllStudentsDto {

    @Builder
    public record Response(
        List<ManagedStudentVo> students
    ) {};
}
