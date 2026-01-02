package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.mapper.DeleteCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DeleteCodeByTeacherUseCase {
    private final DeleteCodeDataMapper deleteCodeDataMapper;

    public DeleteCodeData.DeleteCodeResult deleteCode(DeleteCodeData.DeleteCodeCommand command) {
        // logic
        Code deletedCode = Code.builder().build();
        return deleteCodeDataMapper.toResult(deletedCode);
    }

}
