package com.process.sh4re.domain.code.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.presentation.docs.request.CreateCodeRequestDoc;
import com.process.sh4re.domain.code.presentation.docs.request.UpdateCodeRequestDoc;
import com.process.sh4re.domain.code.presentation.docs.response.CreateCodeResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.CreateCodeSubjectNotFoundResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.DeleteCodeResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.GetCodeDetailResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.GetCodesListResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.LikeCodeResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.UpdateCodeResponseDoc;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Code API", description = "Code 관련 API")
public interface CodeControllerDocument {

    @Operation(
            summary = "코드 목록 조회",
            description = "과목별 코드 목록을 조회합니다. 정렬 옵션과 작성자 필터를 지원합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 목록 조회 성공",
                    content = @Content(
                            schema = @Schema(implementation = GetCodesListResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> getCodesList(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과목 ID", required = true, example = "1")
            @PathVariable(name = "subject_id") Long subjectId,
            @Parameter(description = "작성자 ID (필터링 옵션, 작성하지 않을 시 전체 조회)", required = false, example = "1")
            @RequestParam(name = "author_id", required = false) Long authorId,
            @Parameter(description = "정렬 기준 (RECENT, POPULAR)", required = false, example = "RECENT")
            @RequestParam(name = "sort", required = false, defaultValue = "RECENT") String sort,
            @Parameter(description = "마지막 코드 ID (커서 페이지네이션)", required = false, example = "10")
            @RequestParam(name = "last_code_id", required = false) Long lastCodeId
    );

    @Operation(
            summary = "코드 상세 조회",
            description = "특정 코드의 상세 정보를 조회합니다. 코드 내용, 좋아요 수, 댓글 등을 포함합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 상세 조회 성공",
                    content = @Content(
                            schema = @Schema(implementation = GetCodeDetailResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> getCodeDetail(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "코드 등록",
            description = "과목에 대한 코드를 작성합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "코드 등록 성공",
                    content = @Content(
                            schema = @Schema(implementation = CreateCodeResponseDoc.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "과목 찾기 실패",
                    content = @Content(
                            schema = @Schema(implementation = CreateCodeSubjectNotFoundResponseDoc.class)
                    )
            ),
    })

    ResponseEntity<?> createCode(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestBody(
                    description = "코드 등록 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CreateCodeRequestDoc.class)
                    )
            )
            CreateCodeDto.Request request
    );

    @Operation(
            summary = "코드 수정",
            description = "작성한 코드를 수정합니다. 본인이 작성한 코드만 수정할 수 있습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 수정 성공",
                    content = @Content(
                            schema = @Schema(implementation = UpdateCodeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> updateCode(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "코드 수정 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = UpdateCodeRequestDoc.class)
                    )
            )
            UpdateCodeDto.Request request
    );

    @Operation(
            summary = "코드 삭제",
            description = "작성한 코드를 삭제합니다. 본인이 작성한 코드만 삭제할 수 있습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 삭제 성공",
                    content = @Content(
                            schema = @Schema(implementation = DeleteCodeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> deleteCode(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "코드 좋아요",
            description = "코드에 좋아요를 추가하거나 취소합니다. 토글 방식으로 동작합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "좋아요 상태 변경 성공",
                    content = @Content(
                            schema = @Schema(implementation = LikeCodeResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> likeCode(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
