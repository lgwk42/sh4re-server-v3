package com.process.sh4re.domain.subject.presentation.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUseCase;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.DeleteSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectDto;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.DeleteSubjectDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teacher/subjects")
@RequiredArgsConstructor
public class TeacherSubjectController {
    private final CreateSubjectUseCase createSubjectUseCase;
    private final UpdateSubjectUseCase updateSubjectUseCase;
    private final DeleteSubjectUseCase deleteSubjectUseCase;
    private final CreateSubjectDtoMapper createSubjectDtoMapper;
    private final UpdateSubjectDtoMapper updateSubjectDtoMapper;
    private final DeleteSubjectDtoMapper deleteSubjectDtoMapper;

    @PostMapping
    public ApiResponse<CreateSubjectDto.Response> createSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateSubjectDto.Request request) {
        
        CreateSubjectData.Command command = request.toCommand(authUser.toActor());
        CreateSubjectData.Result result = createSubjectUseCase.createSubject(command);
        CreateSubjectDto.Response response = createSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 생성을 성공했습니다.", HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ApiResponse<UpdateSubjectDto.Response> updateSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody UpdateSubjectDto.Request request) {
        
        UpdateSubjectData.Command command = request.toCommand(authUser.toActor(), id);
        UpdateSubjectData.Result result = updateSubjectUseCase.updateSubject(command);
        UpdateSubjectDto.Response response = updateSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 수정을 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<DeleteSubjectDto.Response> deleteSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {
        
        DeleteSubjectData.Command command = DeleteSubjectData.Command.from(authUser.toActor(), id);
        DeleteSubjectData.Result result = deleteSubjectUseCase.deleteSubject(command);
        DeleteSubjectDto.Response response = deleteSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 삭제를 성공했습니다.", HttpStatus.OK);
    }
}
