package com.process.sh4re.domain.assignment.presentation;

import com.process.sh4re.domain.assignment.application.data.FindAttachedFilesData;
import com.process.sh4re.domain.assignment.application.data.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.UploadAssignmentData;
import com.process.sh4re.domain.assignment.application.usecase.FindAttachedFilesUseCase;
import com.process.sh4re.domain.assignment.application.usecase.FindUnitAssignmentsUseCase;
import com.process.sh4re.domain.assignment.application.usecase.UploadAssignmentUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.FindAttachedFilesDto;
import com.process.sh4re.domain.assignment.presentation.dto.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.UploadAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.mapper.FindAttachedFilesDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.FindUnitAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.UploadAssignmentDtoMapper;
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
}