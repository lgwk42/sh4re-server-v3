package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.application.mapper.CreateCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CreateCodeUseCase {
    private final CreateCodeDataMapper createCodeDataMapper;

    public CreateCodeData.CreateCodeResult createCode(CreateCodeData.CreateCodeCommand command) {
        // logic
        Code savedCode = Code.builder().build();
        return createCodeDataMapper.toResult(savedCode);
    }

}
