package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetAllStudentsData;
import com.process.sh4re.domain.user.presentation.vo.ManagedStudentVo;
import java.util.List;

public class GetAllStudentsDataMapper {

    private GetAllStudentsDataMapper() {}

    public static GetAllStudentsData.Result toResult(List<ManagedStudentVo> students) {
        return GetAllStudentsData.Result.builder()
            .students(students)
            .build();
    }
}
