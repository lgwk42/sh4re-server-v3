package com.process.sh4re.domain.code.presentation.docs.response;

import java.time.LocalDateTime;
import java.util.List;

import com.process.sh4re.domain.code.presentation.dto.GetCodeDetailDto;
import com.process.sh4re.domain.code.vo.AuthorVo;
import com.process.sh4re.domain.code.vo.CommentAuthorVo;
import com.process.sh4re.domain.code.vo.CommentVo;
import com.process.sh4re.domain.code.vo.SubjectVo;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "코드 상세 조회 성공 응답", example = """
    {
        "success": true,
        "message": "코드 상세 조회를 성공했습니다.",
        "data": {
            "id": 1,
            "title": "웹기 수행평가 프로젝트",
            "description": "지역 노인을 위한 서비스",
            "code": "<html><body>...</body></html>",
            "like_count": 5,
            "is_liked": true,
            "author": {
                "id": 1,
                "name": "김철수",
                
            },
            "language": "HTML",
            "created_at": "2026-01-07T12:34:56",
            "subject": {
                "id": 2,
                "name": "웹 프로그래밍"
            },
            "comments": [
                {
                    "id": 1,
                    "content": "잘 작성하셨네요!",
                    "author": {
                        "id": 2,
                        "name": "이영희"
                    },
                    "created_at": "2026-01-07T13:00:00",
                    "updated_at": "2026-01-07T13:00:00"
                }
            ]
        }
    }
""")
public class GetCodeDetailResponseDoc extends SuccessResponseDoc {

    @Schema(description = "코드 상세 정보")
    public GetCodeDetailDto.Response data;

    public GetCodeDetailResponseDoc() {
        this.message = "코드 상세 조회를 성공했습니다.";
        this.success = true;
        this.data = GetCodeDetailDto.Response.builder()
                .id(1L)
                .title("웹기 수행평가 프로젝트")
                .description("지역 노인을 위한 서비스")
                .code("<html><body>...</body></html>")
                .likeCount(5)
                .isLiked(true)
                .author(AuthorVo.builder()
                    .id(1L)
                    .name("김철수")
                    .build())
                .language("HTML")
                .createdAt(LocalDateTime.now())
                .subject(SubjectVo.builder()
                        .id(2L)
                        .name("웹 프로그래밍")
                        .build())
                .comments(List.of(
                        CommentVo.builder()
                                .id(1L)
                                .content("잘 작성하셨네요!")
                                .author(CommentAuthorVo.builder()
                                        .id(2L)
                                        .name("이영희")
                                        .build())
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .build()
                ))
                .build();
    }
}
