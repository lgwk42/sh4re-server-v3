package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 수정 성공 응답", example = """
    {
        "success": true,
        "message": "공지를 성공적으로 수정했습니다."
    }
""")
public class UpdateNoticeResponseDoc extends SuccessResponseDoc {

    public UpdateNoticeResponseDoc() {
        this.message = "공지를 성공적으로 수정했습니다.";
        this.success = true;
    }
}