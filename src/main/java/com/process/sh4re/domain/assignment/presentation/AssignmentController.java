package com.process.sh4re.domain.assignment.presentation;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.*;
import com.process.sh4re.domain.assignment.application.usecase.*;
import com.process.sh4re.domain.assignment.presentation.dto.*;
import com.process.sh4re.domain.assignment.presentation.mapper.*;
import com.process.sh4re.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final UploadAssignmentUseCase uploadAssignmentUseCase;
    private final FindAttachedFilesUseCase findAttachedFilesUseCase;
    private final FindUnitAssignmentsUseCase findUnitAssignmentsUseCase;
    private final CancelAssignmentUseCase cancelAssignmentUseCase;
    private final CreateTestCaseUseCase createTestCaseUseCase;
    private final FixTestCaseUseCase fixTestCaseUseCase;
    private final DeleteTestCaseUseCase deleteTestCaseUseCase;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<UploadAssignmentDto.Response>> uploadAssignment(
            @Valid @RequestBody UploadAssignmentDto.Request request
    ) {
        UploadAssignmentData.Command command = request.toCommand();
        UploadAssignmentData.Result result = uploadAssignmentUseCase.uploadAssignment(command);
        UploadAssignmentDto.Response response = UploadAssignmentDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/assignments/upload"))
                .body(ApiResponse.success(response, "첨부 파일이 성공적으로 업로드됐습니다.", HttpStatus.CREATED)
        );
    }

    @GetMapping("/files/{id}")
    public ResponseEntity<ApiResponse<FindAttachedFilesDto.Response>> findAttachedFiles(
            @PathVariable Long id
    ) {
        FindAttachedFilesData.Result result = findAttachedFilesUseCase.findAttachedFiles(id);
        FindAttachedFilesDto.Response response = FindAttachedFilesDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "첨부 파일 조히에 성공했습니다.", HttpStatus.OK));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<FindUnitAssignmentsDto.Response>> findUnitAssignments() {
        FindUnitAssignmentsData.Result result = findUnitAssignmentsUseCase.findUnitAssignments();
        FindUnitAssignmentsDto.Response response = FindUnitAssignmentsDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "과제 조회를 성공했습니다.", HttpStatus.OK));
    }

    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<CancelAssignmentsDto.Response>> cancelAssignments(
            @PathVariable Long id
    ) {
        CancelAssignmentsData.Result result = cancelAssignmentUseCase.cancelAssignment(id);
        CancelAssignmentsDto.Response response = CancelAssignmentsDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "과제를 성공적으로 제출 취소했습니다.", HttpStatus.OK));
    }

    @PostMapping("/{id}/testcases")
    public ResponseEntity<ApiResponse<CreateTestCaseDto.Response>> createTestCase(
            @PathVariable Long id
    ) {
        CreateTestCaseData.Result result = createTestCaseUseCase.createTestCase(id);
        CreateTestCaseDto.Response response = CreateTestCaseDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/assignments/" + id + "/testcases"))
                .body(ApiResponse.success(response, "테스트케이스가 성공적으로 생성되었습니다.", HttpStatus.CREATED)
        );
    }

    @PatchMapping("/{assignmentId}/testcase/{testcaseId}")
    public ResponseEntity<ApiResponse<FixTestCaseDto.Response>> fixTestCase(
            @JsonProperty("assignment_id") @PathVariable Long assignmentsId,
            @JsonProperty("testcase_id") @PathVariable Long testcaseId
    ) {
        FixTestCaseData.Result result = fixTestCaseUseCase.fixTestCase(assignmentsId, testcaseId);
        FixTestCaseDto.Response response = FixTestCaseDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "테스트케이스가 성공적으로 수정되었습니다.", HttpStatus.OK));
    }

    @DeleteMapping("/{assignmentId}/testcase/{testcaseId}")
    public ResponseEntity<ApiResponse<DeleteTestCaseDto.Response>> deleteTestCase(
            @JsonProperty("assignment_id") @PathVariable Long assignmentsId,
            @JsonProperty("testcase_id") @PathVariable Long testcaseId
    ) {
        DeleteTestCaseData.Result result = deleteTestCaseUseCase.deleteTestCase(assignmentsId, testcaseId);
        DeleteTestCaseDto.Response response = DeleteTestCaseDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "테스트케이스가 성공적으로 삭제되었습니다.", HttpStatus.OK));
    }
}