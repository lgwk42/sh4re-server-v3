package com.process.sh4re.domain.unit.presentation.docs.controller;

import com.process.sh4re.domain.unit.presentation.docs.request.CreateUnitRequestDoc;
import com.process.sh4re.domain.unit.presentation.docs.request.FixUnitRequestDoc;
import com.process.sh4re.domain.unit.presentation.docs.response.CreateUnitResponseDoc;
import com.process.sh4re.domain.unit.presentation.docs.response.DeleteUnitResponseDoc;
import com.process.sh4re.domain.unit.presentation.docs.response.FixUnitResponseDoc;
import com.process.sh4re.domain.unit.presentation.docs.response.GetUnitResponseDoc;
import com.process.sh4re.domain.unit.presentation.docs.response.GetUnitsResponseDoc;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto;
import com.process.sh4re.domain.unit.presentation.dto.FixUnitDto;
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

@Tag(name = "Unit API", description = "소단원 API")
public interface UnitControllerDocument {

    @Operation(summary = "소단원 생성", description = "새로운 소단원을 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "소단원 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateUnitResponseDoc.class)))
    })
    ResponseEntity<?> createUnit(
            @RequestBody(
                    description = "소단원 생성 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateUnitRequestDoc.class))
            )
            CreateUnitDto.Request request
    );

    @Operation(summary = "소단원 수정", description = "기존 소단원을 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "소단원 수정 성공",
                    content = @Content(schema = @Schema(implementation = FixUnitResponseDoc.class)))
    })
    ResponseEntity<?> fixUnit(
            @Parameter(description = "소단원 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "소단원 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = FixUnitRequestDoc.class))
            )
            FixUnitDto.Request request
    );

    @Operation(summary = "소단원 삭제", description = "소단원을 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "소단원 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteUnitResponseDoc.class)))
    })
    ResponseEntity<?> deleteUnit(
            @Parameter(description = "소단원 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(summary = "소단원 목록 조회", description = "전체 소단원을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "소단원 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetUnitsResponseDoc.class)))
    })
    ResponseEntity<?> findAllUnits();

    @Operation(summary = "소단원 단건 조회", description = "특정 소단원을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "소단원 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetUnitResponseDoc.class)))
    })
    ResponseEntity<?> findUnit(
            @Parameter(description = "소단원 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
