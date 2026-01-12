package com.process.sh4re.domain.user.presentation.docs.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.user.presentation.docs.request.ChangeThemeRequestDoc;
import com.process.sh4re.domain.user.presentation.docs.response.ChangeThemeResponseDoc;
import com.process.sh4re.domain.user.presentation.docs.response.GetMyProfileResponseDoc;
import com.process.sh4re.domain.user.presentation.docs.response.GetUserProfileResponseDoc;
import com.process.sh4re.domain.user.presentation.docs.response.WithdrawUserResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "User API", description = "사용자 API")
public interface UserControllerDocument {

    @Operation(summary = "테마 변경", description = "사용자 테마를 변경합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "테마 변경 성공",
                    content = @Content(schema = @Schema(implementation = ChangeThemeResponseDoc.class)))
    })
    ResponseEntity<?> changeTheme(
            @RequestBody(
                    description = "테마 변경 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ChangeThemeRequestDoc.class))
            )
            ChangeThemeDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "내 프로필 조회", description = "로그인한 사용자의 프로필을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "본인 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetMyProfileResponseDoc.class)))
    })
    ResponseEntity<?> getMyProfile(
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "회원 탈퇴", description = "사용자 계정을 탈퇴 처리합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "회원 탈퇴 성공",
                    content = @Content(schema = @Schema(implementation = WithdrawUserResponseDoc.class)))
    })
    ResponseEntity<?> withdrawUser();

    @Operation(summary = "사용자 프로필 조회", description = "사용자 ID로 프로필을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "사용자 프로필 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetUserProfileResponseDoc.class)))
    })
    ResponseEntity<?> getUserProfile(
            @Parameter(description = "사용자 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
