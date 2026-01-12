package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.ErrorResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "코드 등록 성공 응답", example = """
    {
      "code": "SUBJECT_NOT_FOUND",
      "message": "과목을 찾을 수 없습니다.",
      "timestamp": "2026-01-07T12:34:56.789"
    }
""")
public class CreateCodeSubjectNotFoundResponseDoc extends ErrorResponseDoc {

}