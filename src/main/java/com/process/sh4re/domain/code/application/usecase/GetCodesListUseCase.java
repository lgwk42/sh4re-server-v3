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

    public GetCodesListData.GetCodesListResult getCodesList(GetCodesListData.GetCodesListCommand command) {
        // TODO: subjectId, authorId, sort 조건에 맞는 조회 쿼리 구현 필요
        // 현재는 전체 코드 조회
        List<Code> codes = codeRepository.findAll();
        
        return getCodesListDataMapper.toResult(codes);
    }
}
