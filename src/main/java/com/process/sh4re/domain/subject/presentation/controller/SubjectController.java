package com.process.sh4re.domain.subject.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.GetSubjectsListUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectUnitDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.GetSubjectsListDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectUnitDtoMapper;
import com.process.sh4re.global.exception.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {
    private final GetSubjectsListUseCase getSubjectsListUseCase;
    private final GetSubjectsListDtoMapper getSubjectsListDtoMapper;
    private final CreateSubjectUnitUseCase createSubjectUnitUseCase;
    private final UpdateSubjectUnitUseCase updateSubjectUnitUseCase;
    private final DeleteSubjectUnitUseCase deleteSubjectUnitUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetSubjectsListDto.Response>> getSubjectsList() {
        GetSubjectsListData.Command command = GetSubjectsListData.Command.builder().build();
        GetSubjectsListData.Result result = getSubjectsListUseCase.getSubjectsList(command);
        GetSubjectsListDto.Response response = getSubjectsListDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "과목 목록 조회를 성공했습니다.", HttpStatus.OK));
    }

    @PostMapping("/{id}/unit")
    public ResponseEntity<ApiResponse<CreateSubjectUnitDto.Response>> createSubjectUnit(
            @PathVariable Long id,
            @Valid @RequestBody CreateSubjectUnitDto.Request request
    ) {
        CreateSubjectUnitData.Command command = request.toCommand();
        CreateSubjectUnitData.Result result = createSubjectUnitUseCase.createSubjectUnit(id, command);
        CreateSubjectUnitDto.Response response = CreateSubjectUnitDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/subjects/" + id + "/unit"))
                .body(ApiResponse.success(response, "단원 정보를 성공적으로 생성했습니다.", HttpStatus.CREATED)
        );
    }

    @PatchMapping("/{subjectId}/units/{unitId}")
    public ResponseEntity<ApiResponse<UpdateSubjectUnitDto.Response>> updateSubjectUnit(
            @JsonProperty("subject_id") @PathVariable Long subjectId,
            @JsonProperty("unit_id") @PathVariable Long unitId,
            @Valid @RequestBody UpdateSubjectUnitDto.Request request
    ) {
        UpdateSubjectUnitData.Command command = request.toCommand();
        UpdateSubjectUnitData.Result result = updateSubjectUnitUseCase.updateSubjectUnit(subjectId, unitId, command);
        UpdateSubjectUnitDto.Response response = UpdateSubjectUnitDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "단원 정보를 성공적으로 수정했습니다.", HttpStatus.OK));
    }

    @DeleteMapping("/{subjectId}/units/{unitId}")
    public ResponseEntity<ApiResponse<Void>> deleteSubjectUnit(
            @JsonProperty("subject_id") @PathVariable Long subjectId,
            @JsonProperty("unit_id") @PathVariable Long unitId
    ) {
        deleteSubjectUnitUseCase.deleteSubjectUnit(subjectId, unitId);

        return ResponseEntity.ok(ApiResponse.success("단원 정보를 성공적으로 삭제했습니다.", HttpStatus.OK));
    }
}
