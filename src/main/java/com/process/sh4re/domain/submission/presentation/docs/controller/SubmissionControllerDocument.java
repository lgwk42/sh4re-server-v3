package com.process.sh4re.domain.submission.presentation.docs.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.submission.presentation.docs.request.SubmitSubmissionRequestDoc;
import com.process.sh4re.domain.submission.presentation.docs.response.CancelSubmissionResponseDoc;
import com.process.sh4re.domain.submission.presentation.docs.response.FindSubmissionResponseDoc;
import com.process.sh4re.domain.submission.presentation.docs.response.SubmitSubmissionResponseDoc;
import com.process.sh4re.domain.submission.presentation.dto.SubmitSubmissionDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Submission API", description = "과제 제출 API")
public interface SubmissionControllerDocument {

    @Operation(summary = "과제 제출", description = "그룹 과제에 제출물을 등록합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 제출 성공",
                    content = @Content(schema = @Schema(implementation = SubmitSubmissionResponseDoc.class)))
    })
    ResponseEntity<?> submitSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 과제 ID", required = true, example = "10")
            @PathVariable Long id,
            @RequestBody(
                    description = "제출 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SubmitSubmissionRequestDoc.class))
            )
            SubmitSubmissionDto.Request request
    );

    @Operation(summary = "과제 제출 조회", description = "제출된 과제 정보를 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 조회 성공",
                    content = @Content(schema = @Schema(implementation = FindSubmissionResponseDoc.class)))
    })
    ResponseEntity<?> findSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "제출 ID", required = true, example = "3")
            @PathVariable Long id
    );

    @Operation(summary = "과제 제출 취소", description = "제출된 과제를 취소합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 제출 취소 성공",
                    content = @Content(schema = @Schema(implementation = CancelSubmissionResponseDoc.class)))
    })
    ResponseEntity<?> cancelSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "제출 ID", required = true, example = "3")
            @PathVariable Long id
    );
}
