package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.stereotype.Component;

@Component
public class DeleteCommentDataMapper {
    public DeleteCommentData.DeleteCommentResult toResult(Code code) {
        return DeleteCommentData.DeleteCommentResult.builder()
                .id(code.getCodeId())
                .build();
    }
}
