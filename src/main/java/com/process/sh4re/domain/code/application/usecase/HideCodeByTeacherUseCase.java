package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.application.mapper.HideCodeByTeacherDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HideCodeByTeacherUseCase {
    private final HideCodeByTeacherDataMapper hideCodeByTeacherDataMapper;

    public HideCodeByTeacherData.HideCodeByTeacherResult hideCode(HideCodeByTeacherData.HideCodeByTeacherCommand command) {
        // logic
        Code hiddenCode = new Code();
        return hideCodeByTeacherDataMapper.toResult(hiddenCode);
    }
}
