package com.process.sh4re.domain.assignment.presentation.docs.controller;

import com.process.sh4re.domain.assignment.presentation.docs.request.PresignAssignmentRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.MakeFileAccessUrlResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.PresignAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.dto.all.PresignAssignmentDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Assignment API", description = "과제 공통 기능 API")
public interface AssignmentAllControllerDocument {

    @Operation(summary = "과제 첨부 파일 업로드 URL 발급", description = "첨부 파일 업로드를 위한 presigned URL을 발급합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "업로드 URL 발급 성공",
                    content = @Content(schema = @Schema(implementation = PresignAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> uploadAssignment(
            @RequestBody(
                    description = "업로드 URL 발급 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = PresignAssignmentRequestDoc.class))
            )
            PresignAssignmentDto.Request request
    );

    @Operation(summary = "과제 첨부 파일 접근 URL 발급", description = "첨부 파일 접근을 위한 URL을 발급합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "접근 URL 발급 성공",
                    content = @Content(schema = @Schema(implementation = MakeFileAccessUrlResponseDoc.class)))
    })
    ResponseEntity<?> makeFileAccessUrl(
            @Parameter(description = "첨부 파일 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
