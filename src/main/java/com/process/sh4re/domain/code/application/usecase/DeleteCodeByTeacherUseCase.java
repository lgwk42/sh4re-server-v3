package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.mapper.DeleteCodeDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCodeByTeacherUseCase {

    private final DeleteCodeDataMapper deleteCodeDataMapper;

    public DeleteCodeData.DeleteCodeResult deleteCode(DeleteCodeData.DeleteCodeCommand command) {
        // logic
        Code deletedCode = new Code();
        return deleteCodeDataMapper.toResult(deletedCode);
    }

}
