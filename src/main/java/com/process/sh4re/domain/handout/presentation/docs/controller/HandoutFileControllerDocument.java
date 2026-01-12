package com.process.sh4re.domain.handout.presentation.docs.controller;

import com.process.sh4re.domain.handout.presentation.docs.request.CreateHandoutFilePresignRequestDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.CreateHandoutFilePresignResponseDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.GetHandoutFileAccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutFilePresignDto;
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

@Tag(name = "Handout API", description = "수업자료 파일 API")
public interface HandoutFileControllerDocument {

    @Operation(summary = "수업자료 첨부 파일 업로드 URL 발급", description = "첨부 파일 업로드를 위한 presigned URL을 발급합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "업로드 URL 발급 성공",
                    content = @Content(schema = @Schema(implementation = CreateHandoutFilePresignResponseDoc.class)))
    })
    ResponseEntity<?> createPresignedUrl(
            @RequestBody(
                    description = "업로드 URL 발급 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateHandoutFilePresignRequestDoc.class))
            )
            CreateHandoutFilePresignDto.Request request
    );

    @Operation(summary = "수업자료 첨부 파일 접근 URL 발급", description = "첨부 파일 접근 URL을 발급합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "접근 URL 발급 성공",
                    content = @Content(schema = @Schema(implementation = GetHandoutFileAccessResponseDoc.class)))
    })
    ResponseEntity<?> getFileAccessUrl(
            @Parameter(description = "첨부 파일 ID", required = true, example = "10")
            @PathVariable Long id
    );
}
