package com.process.sh4re.domain.user.application.mapper;

import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;

public class GetCurrentClassPlacementDataMapper {

    private GetCurrentClassPlacementDataMapper() {}

    public static GetCurrentStudentInfoData.Result toResult(StudentInfo studentInfo) {
        return GetCurrentStudentInfoData.Result.builder()
            .userId(studentInfo.getUser().getId())
            .studentInfo(studentInfo)
            .build();
    }
}
