package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.GetCodesListData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class GetCodesListUseCase {

    public GetCodesListData.GetCodesListResult getCodesList(GetCodesListData.GetCodesListCommand command) {
        // TODO: 실제 비즈니스 로직 구현
        // 현재는 더미 데이터 반환
        List<GetCodesListData.CodeResult> codes = new ArrayList<>();
        
        // 더미 데이터
        GetCodesListData.AuthorResult author = GetCodesListData.AuthorResult.builder()
                .id(1L)
                .name("홍길동")
                .profileUrl("https://example.com/profile.jpg")
                .build();
        
        GetCodesListData.SubjectResult subject = GetCodesListData.SubjectResult.builder()
                .id(command.subjectId())
                .name("Java 프로그래밍")
                .build();
        
        GetCodesListData.CodeResult code = GetCodesListData.CodeResult.builder()
                .id(1L)
                .title("샘플 코드")
                .description("샘플 설명")
                .author(author)
                .language("Java")
                .code("public class Main { }")
                .likeCount(10)
                .subject(subject)
                .createdAt(LocalDateTime.now().toString())
                .updatedAt(LocalDateTime.now())
                .build();
        
        codes.add(code);
        
        return GetCodesListData.GetCodesListResult.builder()
                .codes(codes)
                .build();
    }
}
