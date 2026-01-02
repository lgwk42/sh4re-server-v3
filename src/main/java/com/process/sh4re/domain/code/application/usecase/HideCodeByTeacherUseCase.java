package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.application.mapper.HideCodeByTeacherDataMapper;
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
public class HideCodeByTeacherUseCase {
    private final HideCodeByTeacherDataMapper hideCodeByTeacherDataMapper;
    private final CodeRepository codeRepository;
    private final CodeAccessPolicy codeAccessPolicy;

    public HideCodeByTeacherData.Result execute(HideCodeByTeacherData.Command command) {
        // 인가 검증
        codeAccessPolicy.assertCanHideByTeacher(command.actor());

        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // 숨김 상태 변경
        if (command.isHidden()) {
            code.hide();
        } else {
            code.unHide();
        }

        Code updatedCode = codeRepository.save(code);
        return hideCodeByTeacherDataMapper.toResult(updatedCode);
    }
}
