package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.dto.CreateCodeCommand;
import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.code.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCodeUseCase {

    private final CodeRepository codeRepository;

    public Code CreateCode(CreateCodeCommand command) {
        // logic
        return new Code();
    }

}
