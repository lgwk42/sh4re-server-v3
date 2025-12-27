package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.presentation.dto.HideCodeByTeacherDto;
import org.springframework.stereotype.Component;

@Component
public class HideCodeByTeacherDtoMapper {

    public HideCodeByTeacherDto.Response toResponse(HideCodeByTeacherData.HideCodeByTeacherResult result) {
        return HideCodeByTeacherDto.Response.builder()
                .id(result.id())
                .isHidden(result.isHidden())
                .build();
    }
}
