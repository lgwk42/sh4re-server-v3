package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.application.mapper.UpdateCodeDataMapper;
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
public class UpdateCodeUseCase {
    private final CodeRepository codeRepository;
    private final UpdateCodeDataMapper updateCodeDataMapper;
    private final CodeAccessPolicy codeAccessPolicy;

    public UpdateCodeData.Result execute(UpdateCodeData.Command command) {
        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // 인가 검증
        codeAccessPolicy.assertCanUpdate(command.actor(), code);

        // 입력값 trim 처리
        String title = command.title().trim();
        String description = command.description().trim();
        String content = command.code().trim();

        // 업데이트
        code.update(
                title,
                command.language(),
                description,
                content
        );

        Code updatedCode = codeRepository.save(code);
        return updateCodeDataMapper.toResult(updatedCode);
    }
}
