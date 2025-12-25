package com.process.sh4re.domain.assignment.presentation;

import com.process.sh4re.domain.assignment.application.data.UploadAssignmentData;
import com.process.sh4re.domain.assignment.application.usecase.UploadAssignmentUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.UploadAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.mapper.UploadAssignmentDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final UploadAssignmentUseCase uploadAssignmentUseCase;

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
}