package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class HideCodeByTeacherDataMapper {
    public HideCodeByTeacherData.Result toResult(Code code) {
        return HideCodeByTeacherData.Result.builder()
                .id(code.getId())
                .isHidden(code.getIsHidden())
                .build();
    }
}
