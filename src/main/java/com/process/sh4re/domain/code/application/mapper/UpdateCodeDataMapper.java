package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class UpdateCodeDataMapper {
    public UpdateCodeData.UpdateCodeResult toResult(Code code) {
        return UpdateCodeData.UpdateCodeResult.builder()
                .id(code.getId())
                .description(code.getDescription())
                .title(code.getTitle())
                .language(code.getLanguage())
                .build();

    }
}
