package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class CreateCodeDataMapper {
    public CreateCodeData.Result toResult(Code code) {
        return CreateCodeData.Result
                .builder()
                .codeId(code.getId())
                .title(code.getTitle())
                .description(code.getDescription())
                .language(code.getLanguage())
                .subjectId(code.getSubject() != null ? code.getSubject().getId() : null)
                .build();

    }
}
