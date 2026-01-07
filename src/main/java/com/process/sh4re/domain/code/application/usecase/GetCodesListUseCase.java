package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.application.mapper.GetCodesListDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetCodesListUseCase {
    private final CodeRepository codeRepository;
    private final SubjectRepository subjectRepository;
    private final GetCodesListDataMapper getCodesListDataMapper;

    public GetCodesListData.Result execute(GetCodesListData.Command command) {

        if (!subjectRepository.existsById(command.subjectId())) {
            throw new SubjectNotFoundException();
        }

        // 학생의 경우 isHidden 필터링을 위해 currentUserId 전달
        Boolean isHidden = command.actor().isStudent() ? false : null;
        Long currentUserId = command.actor().userId();
        Pageable pageable = PageRequest.of(0, 20);

        // 1. 커서(Cursor) 데이터 준비
        Integer lastLikeCount = null;
        LocalDateTime lastCreatedAt = null;

        // lastCodeId가 있다면, DB에서 그 글의 정보를 미리 가져옴 (쿼리 1회 발생)
        if (command.lastCodeId() != null) {
            Code lastCode = codeRepository.findById(command.lastCodeId())
                    .orElseThrow(CodeNotFoundException::new);

            lastLikeCount = lastCode.getLikeCount();
            lastCreatedAt = lastCode.getCreatedAt();
        }
        
        // 2. 검색 쿼리 실행 (최적화된 쿼리)
        Slice<Code> codes = codeRepository.findCodesWithFilters(
                command.subjectId(),
                command.authorId(),
                isHidden,
                currentUserId,
                command.sort(),
                command.lastCodeId(),
                lastLikeCount,
                lastCreatedAt,
                pageable
        );
        
        return getCodesListDataMapper.toResult(codes);
    }
}
