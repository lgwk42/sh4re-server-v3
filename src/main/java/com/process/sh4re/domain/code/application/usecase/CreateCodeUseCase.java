package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.application.mapper.CreateCodeDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCodeUseCase {

    private final CreateCodeDataMapper createCodeDataMapper;

    public CreateCodeData.CreateCodeResult createCode(CreateCodeData.CreateCodeCommand command) {
        // logic
        Code savedCode = new Code();
        return createCodeDataMapper.toResult(savedCode);
    }

}
