package com.process.sh4re.domain.assignment.presentation.controller;

import com.process.sh4re.domain.assignment.application.data.student.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.usecase.student.FindAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.presentation.docs.controller.AssignmentStudentControllerDocument;
import com.process.sh4re.domain.assignment.presentation.dto.student.FindAssignmentDetailedDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.mapper.student.FindAssignmentDetailedDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.FindUnitAssignmentsDtoMapper;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentStudentController implements AssignmentStudentControllerDocument {
    private final FindAssignmentForStudentUseCase findAssignmentForStudentUseCase;

    // 단원별 과제 전체 조회
    @GetMapping("/group/{id}")
    public ResponseEntity<ApiResponse<FindUnitAssignmentsDto.Response>> findUnitAssignments(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        FindUnitAssignmentsData.Command command = FindUnitAssignmentsData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        FindUnitAssignmentsData.Result result = findAssignmentForStudentUseCase.execute(command);
        FindUnitAssignmentsDto.Response response = FindUnitAssignmentsDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 조회를 성공했습니다.", HttpStatus.OK);
    }

    // 특정 과제 상세 조회
    @GetMapping("/group-assignment/{id}")
    public ResponseEntity<ApiResponse<FindAssignmentDetailedDto.Response>> findAssignmentDetailed(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        FindAssignmentDetailedData.Command command = FindAssignmentDetailedData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        FindAssignmentDetailedData.Result result = findAssignmentForStudentUseCase.execute(command);
        FindAssignmentDetailedDto.Response response = FindAssignmentDetailedDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 조회를 성공했습니다.", HttpStatus.OK);
    }
}
