package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.application.mapper.CreateCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class CreateCodeUseCase {
    private final CreateCodeDataMapper createCodeDataMapper;
    private final CodeRepository codeRepository;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;

    public CreateCodeData.Result execute(CreateCodeData.Command command) {
        // Subject 유효성 검증
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);

        // 입력값 trim 처리
        String title = command.title().trim();
        String description = command.description().trim();
        String content = command.code().trim();

        // Code 엔티티 생성
        Code code = Code.builder()
                .title(title)
                .language(command.language())
                .description(description)
                .content(content)
                .subject(subject)
                .user(userRepository.getReferenceById(command.actor().userId()))
                .isHidden(false)
                .likeCount(0)
                .build();

        Code savedCode = codeRepository.save(code);
        return createCodeDataMapper.toResult(savedCode);
    }
}
