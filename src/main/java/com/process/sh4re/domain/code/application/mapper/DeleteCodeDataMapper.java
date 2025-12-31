package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class DeleteCodeDataMapper {
    public DeleteCodeData.DeleteCodeResult toResult(Code code) {
        return DeleteCodeData.DeleteCodeResult.builder()
                .id(code.getCodeId())
                .build();
    }
}
