package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class UpdateCodeDataMapper {
    public UpdateCodeData.Result toResult(Code code) {
        return UpdateCodeData.Result.builder()
                .id(code.getId())
                .description(code.getDescription())
                .title(code.getTitle())
                .language(code.getLanguage())
                .subjectId(code.getSubject() != null ? code.getSubject().getId() : null)
                .build();

    }
}
