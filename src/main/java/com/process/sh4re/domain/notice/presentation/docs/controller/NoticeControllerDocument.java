package com.process.sh4re.domain.notice.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.notice.presentation.docs.request.CreateNoticeRequestDoc;
import com.process.sh4re.domain.notice.presentation.docs.request.UpdateNoticeRequestDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.CreateNoticeResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.DeleteNoticeResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.GetAllNoticesResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.GetNoticeFileAccessResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.GetNoticeResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.IssueNoticeFilePresignResponseDoc;
import com.process.sh4re.domain.notice.presentation.docs.response.UpdateNoticeResponseDoc;
import com.process.sh4re.domain.notice.presentation.dto.CreateNoticeDto;
import com.process.sh4re.domain.notice.presentation.dto.UpdateNoticeDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Notice API", description = "공지사항 관련 API")
public interface NoticeControllerDocument {

    @Operation(
            summary = "공지사항 목록 조회",
            description = "과목별 공지사항 목록을 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "공지사항 목록 조회 성공",
                    content = @Content(
                            schema = @Schema(implementation = GetAllNoticesResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> getAllNotice(
            @Parameter(description = "과목 ID", required = true, example = "1")
            @RequestParam String subjectId
    );

    @Operation(
            summary = "공지사항 상세 조회",
            description = "특정 공지사항의 상세 정보를 조회합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "공지사항 상세 조회 성공",
                    content = @Content(
                            schema = @Schema(implementation = GetNoticeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> getNotice(
            @Parameter(description = "공지사항 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "공지사항 첨부 파일 접근 URL 발급",
            description = "공지사항 첨부 파일에 접근할 수 있는 URL을 발급합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "첨부 파일 접근 URL 발급 성공",
                    content = @Content(
                            schema = @Schema(implementation = GetNoticeFileAccessResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> getNoticeFileAccess(
            @Parameter(description = "첨부 파일 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "공지사항 첨부 파일 업로드 URL 발급",
            description = "공지사항 첨부 파일을 업로드할 수 있는 URL을 발급합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "첨부 파일 업로드 URL 발급 성공",
                    content = @Content(
                            schema = @Schema(implementation = IssueNoticeFilePresignResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> issueNoticeFilePresign();

    @Operation(
            summary = "공지사항 등록",
            description = "새로운 공지사항을 등록합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "공지사항 등록 성공",
                    content = @Content(
                            schema = @Schema(implementation = CreateNoticeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> createNotice(
            @RequestBody(
                    description = "공지사항 등록 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CreateNoticeRequestDoc.class)
                    )
            )
            CreateNoticeDto.Request request
    );

    @Operation(
            summary = "공지사항 수정",
            description = "기존 공지사항을 수정합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "공지사항 수정 성공",
                    content = @Content(
                            schema = @Schema(implementation = UpdateNoticeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> updateNotice(
            @RequestBody(
                    description = "공지사항 수정 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = UpdateNoticeRequestDoc.class)
                    )
            )
            UpdateNoticeDto.Request request,
            @Parameter(description = "공지사항 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "공지사항 삭제",
            description = "공지사항을 삭제합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "공지사항 삭제 성공",
                    content = @Content(
                            schema = @Schema(implementation = DeleteNoticeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> deleteNotice(
            @Parameter(description = "공지사항 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
