package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.application.mapper.GetCodesListDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(transactionManager = "tenantTransactionManager", readOnly = true)
@RequiredArgsConstructor
public class GetCodesListUseCase {
    private final CodeRepository codeRepository;
    private final GetCodesListDataMapper getCodesListDataMapper;

    public GetCodesListData.Result execute(GetCodesListData.Command command) {
        // 학생의 경우 isHidden 필터링을 위해 currentUserId 전달
        Boolean isHidden = command.actor().isStudent() ? false : null;
        Long currentUserId = command.actor().userId();
        
        // DB 레벨에서 필터링 및 정렬 수행
        List<Code> codes = codeRepository.findCodesWithFilters(
                command.subjectId(),
                command.authorId(),
                isHidden,
                currentUserId,
                command.sort()
        );
        
        return getCodesListDataMapper.toResult(codes);
    }
}
