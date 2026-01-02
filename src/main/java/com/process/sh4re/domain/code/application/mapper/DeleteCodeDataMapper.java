package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class DeleteCodeDataMapper {
    public DeleteCodeData.Result toResult(Code code) {
        return DeleteCodeData.Result.builder()
                .id(code.getId())
                .build();
    }
}
