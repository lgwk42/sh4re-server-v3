package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.application.mapper.LikeCodeDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LikeCodeUseCase {
    private final LikeCodeDataMapper likeCodeDataMapper;

    public LikeCodeData.LikeCodeResult likeCode(LikeCodeData.LikeCodeCommand command) {
        // logic
        Code likedCode = new Code();
        return likeCodeDataMapper.toResult(likedCode);
    }

}
