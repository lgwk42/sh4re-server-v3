package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 등록 성공 응답", example = """
    {
        "success": true,
        "message": "공지를 성공적으로 등록했습니다."
    }
""")
public class CreateNoticeResponseDoc extends SuccessResponseDoc {

    public CreateNoticeResponseDoc() {
        this.message = "공지를 성공적으로 등록했습니다.";
        this.success = true;
    }
}