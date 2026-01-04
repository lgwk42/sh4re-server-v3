package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.MakeFileAccessUrlData;
import org.springframework.stereotype.Component;

@Component
public class MakeFileAccessUrlUseCase {
    // 파일 접근 url 생성
    public MakeFileAccessUrlData.Result makeFileAccessUrl(Long id) {
        return MakeFileAccessUrlData.Result.builder().build();
    }
}
