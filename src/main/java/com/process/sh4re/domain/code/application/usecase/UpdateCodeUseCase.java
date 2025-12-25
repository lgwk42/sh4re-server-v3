package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.application.mapper.UpdateCodeDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.code.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateCodeUseCase {

    private final CodeRepository codeRepository;
    private final UpdateCodeDataMapper updateCodeDataMapper;

    public UpdateCodeData.UpdateCodeResult updateCode(UpdateCodeData.UpdateCodeCommand command) {
        // logic
        Code updatedCode = new Code();
        return updateCodeDataMapper.toResult(updatedCode);
    }
}
