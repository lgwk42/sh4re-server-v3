package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.application.mapper.UpdateCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.repository.CodeRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UpdateCodeUseCase {
    private final CodeRepository codeRepository;
    private final UpdateCodeDataMapper updateCodeDataMapper;

    public UpdateCodeData.UpdateCodeResult updateCode(UpdateCodeData.UpdateCodeCommand command) {
        // logic
        Code updatedCode = Code.builder().build();
        return updateCodeDataMapper.toResult(updatedCode);
    }
}
