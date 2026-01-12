package com.process.sh4re.domain.handout.presentation.docs.controller;

import com.process.sh4re.domain.handout.presentation.docs.request.CreateHandoutRequestDoc;
import com.process.sh4re.domain.handout.presentation.docs.request.UpdateHandoutRequestDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.CreateHandoutResponseDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.DeleteHandoutResponseDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.GetHandoutDetailResponseDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.GetHandoutsListResponseDoc;
import com.process.sh4re.domain.handout.presentation.docs.response.UpdateHandoutResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutDto;
import com.process.sh4re.domain.handout.presentation.dto.UpdateHandoutDto;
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
import org.springframework.web.bind.annotation.RequestParam;

@Tag(name = "Handout API", description = "수업자료 API")
public interface HandoutControllerDocument {

    @Operation(summary = "수업자료 생성", description = "새로운 수업자료를 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "수업자료 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateHandoutResponseDoc.class)))
    })
    ResponseEntity<?> createHandout(
            @RequestBody(
                    description = "수업자료 생성 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateHandoutRequestDoc.class))
            )
            CreateHandoutDto.Request request
    );

    @Operation(summary = "수업자료 수정", description = "수업자료 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "수업자료 수정 성공",
                    content = @Content(schema = @Schema(implementation = UpdateHandoutResponseDoc.class)))
    })
    ResponseEntity<?> updateHandout(
            @Parameter(description = "수업자료 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "수업자료 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = UpdateHandoutRequestDoc.class))
            )
            UpdateHandoutDto.Request request
    );

    @Operation(summary = "수업자료 목록 조회", description = "과목별 수업자료 목록을 페이지네이션으로 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "수업자료 목록 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetHandoutsListResponseDoc.class)))
    })
    ResponseEntity<?> getHandoutsList(
            @Parameter(description = "과목 ID", required = true, example = "1")
            @RequestParam(name = "subject_id") Long subjectId,
            @Parameter(description = "페이지", example = "0")
            @RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
            @Parameter(description = "페이지 크기", example = "10")
            @RequestParam(name = "size", required = false, defaultValue = "10") Integer size
    );

    @Operation(summary = "수업자료 상세 조회", description = "수업자료 상세 정보를 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "수업자료 상세 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetHandoutDetailResponseDoc.class)))
    })
    ResponseEntity<?> getHandoutDetail(
            @Parameter(description = "수업자료 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(summary = "수업자료 삭제", description = "수업자료를 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "수업자료 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteHandoutResponseDoc.class)))
    })
    ResponseEntity<?> deleteHandout(
            @Parameter(description = "수업자료 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
