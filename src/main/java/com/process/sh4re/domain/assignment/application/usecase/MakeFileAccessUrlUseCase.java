package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.MakeFileAccessUrlData;
import org.springframework.stereotype.Component;

@Component
public class MakeFileAccessUrlUseCase {
    // 파일 접근 url 생성
    public MakeFileAccessUrlData.Result makeFileAccessUrl(Long id) {
        return MakeFileAccessUrlData.Result.builder().build();
    }
}
