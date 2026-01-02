package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.application.mapper.LikeCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LikeCodeUseCase {
    private final LikeCodeDataMapper likeCodeDataMapper;

    public LikeCodeData.LikeCodeResult likeCode(LikeCodeData.LikeCodeCommand command) {
        // logic
        Code likedCode = Code.builder().build();
        return likeCodeDataMapper.toResult(likedCode);
    }

}
