package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class CreateCodeDataMapper {
    public CreateCodeData.CreateCodeResult toResult(Code code) {
        return CreateCodeData.CreateCodeResult
                .builder()
                .codeId(code.getId())
                .title(code.getTitle())
                .description(code.getDescription())
                .language(code.getLanguage())
                .build();

    }
}
