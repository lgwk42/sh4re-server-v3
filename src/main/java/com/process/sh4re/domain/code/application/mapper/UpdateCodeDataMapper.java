package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class UpdateCodeDataMapper {
    public UpdateCodeData.UpdateCodeResult toResult(Code code) {
        return UpdateCodeData.UpdateCodeResult.builder()
                .id(code.getCodeId())
                .description(code.getCodeDescription())
                .title(code.getCodeTitle())
                .language(code.getCodeLanguage())
                .build();

    }
}
