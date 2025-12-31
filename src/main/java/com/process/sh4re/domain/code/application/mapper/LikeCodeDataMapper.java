package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class LikeCodeDataMapper {
    public LikeCodeData.LikeCodeResult toResult(Code code) {
        return LikeCodeData.LikeCodeResult.builder()
                .likeCount(0)
                .isLiked(true)
                .build(); // TODO: edit code entity
    }
}
