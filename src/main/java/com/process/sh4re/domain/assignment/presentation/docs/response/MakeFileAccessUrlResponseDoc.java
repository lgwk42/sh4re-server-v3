package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.all.MakeFileAccessUrlDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 첨부 파일 접근 URL 발급 성공 응답", example = """
    {
        "success": true,
        "message": "첨부 파일 조회 URL을 성공적으로 발급했습니다.",
        "data": {
            "url": "https://s3.example.com/access-url"
        }
    }
""")
public class MakeFileAccessUrlResponseDoc extends SuccessResponseDoc {

    @Schema(description = "접근 URL 정보")
    public MakeFileAccessUrlDto.Response data;
}
