package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.mapper.DeleteCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.policy.CodeAccessPolicy;
import com.process.sh4re.domain.code.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class DeleteCodeByTeacherUseCase {
    private final DeleteCodeDataMapper deleteCodeDataMapper;
    private final CodeRepository codeRepository;
    private final CodeAccessPolicy codeAccessPolicy;

    public DeleteCodeData.Result execute(DeleteCodeData.Command command) {
        // 인가 검증
        codeAccessPolicy.assertCanDeleteByTeacher(command.actor());

        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // 삭제
        codeRepository.delete(code);

        return deleteCodeDataMapper.toResult(code);
    }
}
