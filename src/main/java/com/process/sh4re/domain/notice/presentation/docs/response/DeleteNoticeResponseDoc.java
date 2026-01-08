package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "공지를 성공적으로 삭제했습니다."
    }
""")
public class DeleteNoticeResponseDoc extends SuccessResponseDoc {

    public DeleteNoticeResponseDoc() {
        this.message = "공지를 성공적으로 삭제했습니다.";
        this.success = true;
    }
}