package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.presentation.dto.LikeCodeDto;
import org.springframework.stereotype.Component;

@Component
public class LikeCodeDtoMapper {

    public LikeCodeDto.Response toResponse(LikeCodeData.LikeCodeResult result) {
        return LikeCodeDto.Response.builder()
                .id(result.id())
                .isLiked(result.isLiked())
                .likeCount(result.likeCount())
                .build();
    }

}
