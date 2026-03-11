package com.process.sh4re.domain.assignment.presentation.controller;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.AssignAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.assignment.CreateAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.ExpireAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.FixAssignAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.assignment.DeleteAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.assignment.FixAssignmentData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.FixTestCaseData;
import com.process.sh4re.domain.assignment.application.usecase.teacher.assignment.CreateAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.assignment.DeleteAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.assignment.FixAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment.AssignAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment.DeleteAssignAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment.ExpireAssignAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment.FixAssignAssignmentForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.CreateTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.DeleteTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.FixTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.presentation.docs.controller.AssignmentTeacherControllerDocument;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment.AssignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.CreateAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment.FixAssignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.FixAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.CreateTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.DeleteTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.FixTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.assignment.CreateAssignmentDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.assignment.FixAssignmentDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase.CreateTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase.DeleteTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase.FixTestCaseDtoMapper;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentTeacherController implements AssignmentTeacherControllerDocument {
    private final CreateTestCaseForTeacherUseCase createTestCaseForTeacherUseCase;
    private final FixTestCaseForTeacherUseCase fixTestCaseForTeacherUseCase;
    private final DeleteTestCaseForTeacherUseCase deleteTestCaseForTeacherUseCase;

    private final CreateAssignmentForTeacherUseCase createAssignmentForTeacherUseCase;
    private final FixAssignmentForTeacherUseCase fixAssignmentForTeacherUseCase;
    private final DeleteAssignmentForTeacherUseCase deleteAssignmentForTeacherUseCase;

    private final AssignAssignmentForTeacherUseCase assignAssignmentForTeacherUseCase;
    private final FixAssignAssignmentForTeacherUseCase fixAssignAssignmentForTeacherUseCase;
    private final DeleteAssignAssignmentForTeacherUseCase deleteAssignAssignmentForTeacherUseCase;
    private final ExpireAssignAssignmentForTeacherUseCase expireAssignAssignmentForTeacherUseCase;

    // 테스트 케이스 생성
    @PostMapping("/{id}/testcases")
    public ResponseEntity<ApiResponse<CreateTestCaseDto.Response>> createTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody CreateTestCaseDto.Request request
    ) {
        Actor actor = authUser.toActor();
        CreateTestCaseData.Command command = request.toCommand(actor, id);
        CreateTestCaseData.Result result = createTestCaseForTeacherUseCase.execute(command);
        CreateTestCaseDto.Response response = CreateTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 생성되었습니다.", HttpStatus.CREATED);
    }

    // 테스트 케이스 수정
    @PatchMapping("/testcases/{id}")
    public ResponseEntity<ApiResponse<FixTestCaseDto.Response>> fixTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody FixTestCaseDto.Request request
    ) {
        Actor actor = authUser.toActor();
        FixTestCaseData.Command command = request.toCommand(actor, id);
        FixTestCaseData.Result result = fixTestCaseForTeacherUseCase.execute(command);
        FixTestCaseDto.Response response = FixTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 수정되었습니다.", HttpStatus.OK);
    }

    // 테스트 케이스 삭제
    @DeleteMapping("/testcases/{id}")
    public ResponseEntity<ApiResponse<DeleteTestCaseDto.Response>> deleteTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        DeleteTestCaseData.Command command = DeleteTestCaseData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        DeleteTestCaseData.Result result = deleteTestCaseForTeacherUseCase.execute(command);
        DeleteTestCaseDto.Response response = DeleteTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 삭제되었습니다.", HttpStatus.OK);
    }

    // 과제 생성
    @PostMapping
    public ResponseEntity<ApiResponse<CreateAssignmentDto.Response>> createAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateAssignmentDto.Request request
    ) {
        Actor actor = authUser.toActor();
        CreateAssignmentData.Command command = request.toCommand(actor);
        CreateAssignmentData.Result result = createAssignmentForTeacherUseCase.execute(command);
        CreateAssignmentDto.Response response = CreateAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 생성을 성공했습니다.", HttpStatus.OK);
    }

    // 과제 수정
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<FixAssignmentDto.Response>> fixAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody FixAssignmentDto.Request request
    ) {
        Actor actor = authUser.toActor();
        FixAssignmentData.Command command = request.toCommand(actor, id);
        FixAssignmentData.Result result = fixAssignmentForTeacherUseCase.execute(command);
        FixAssignmentDto.Response response = FixAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 정보 수정에 성공했습니다.", HttpStatus.OK);
    }

    // 과제 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        DeleteAssignmentData.Command command = DeleteAssignmentData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        deleteAssignmentForTeacherUseCase.execute(command);

        return ApiResponse.success( "과제 삭제를 성공했습니다.", HttpStatus.OK);
    }

    // 그룹 과제 생성 (과제 할당)
    @PostMapping("/{assignment_id}/group/{group_id}")
    public ResponseEntity<ApiResponse<Void>> assignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable("assignment_id") Long assignmentId,
            @PathVariable("group_id") Long groupId,
            @Valid @RequestBody AssignAssignmentDto.Request request
    ) {
        Actor actor = authUser.toActor();
        AssignAssignmentData.Command command = request.toCommand(actor, assignmentId, groupId);
        assignAssignmentForTeacherUseCase.execute(command);

        return ApiResponse.success("과제가 성공적으로 할당되었습니다.", HttpStatus.OK);
    }

    // 그룹 과제 수정 (과제 할당 수정)
    @PatchMapping("/group-assignments/{id}")
    public ResponseEntity<ApiResponse<Void>> fixAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody FixAssignAssignmentDto.Request request
    ) {
        Actor actor = authUser.toActor();
        FixAssignAssignmentData.Command command = request.toCommand(actor, id);
        fixAssignAssignmentForTeacherUseCase.execute(command);

        return ApiResponse.success("과제 할당 정보가 성공적으로 수정되었습니다.", HttpStatus.OK);
    }

    // 그룹 과제 삭제 (과제 할당 삭제)
    @DeleteMapping("/group-assignments/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        DeleteAssignmentData.Command command = DeleteAssignmentData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        deleteAssignAssignmentForTeacherUseCase.execute(command);

        return ApiResponse.success("과제 할당이 성공적으로 취소되었습니다.", HttpStatus.OK);
    }

    // 그룹 과제 만료
    @PostMapping("/group-assignments/{id}/expire")
    public ResponseEntity<ApiResponse<Void>> expireAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        ExpireAssignmentData.Command command = ExpireAssignmentData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        expireAssignAssignmentForTeacherUseCase.execute(command);

        return ApiResponse.success("과제 할당이 성공적으로 만료되었습니다.", HttpStatus.OK);
    }
}
