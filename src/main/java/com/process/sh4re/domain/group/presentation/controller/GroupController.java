package com.process.sh4re.domain.group.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.group.application.data.GetMyGroupsData;
import com.process.sh4re.domain.group.application.usecase.GetMyGroupsUseCase;
import com.process.sh4re.domain.group.presentation.dto.GetMyGroupsDto;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController implements com.process.sh4re.domain.group.presentation.docs.controller.GroupControllerDocument {

    private final GetMyGroupsUseCase getMyGroupsUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetMyGroupsDto.Response>> getMyGroups(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer grade
    ) {
        GetMyGroupsDto.Request request = new GetMyGroupsDto.Request(year, grade);
        GetMyGroupsData.Command command = request.toCommand(authUser.toActor());
        GetMyGroupsData.Result result = getMyGroupsUseCase.getMyGroups(command);
        return ApiResponse.success(GetMyGroupsDto.Response.from(result), "내 그룹 목록 조회를 성공했습니다.", HttpStatus.OK);
    }
}