package com.process.sh4re.domain.auth.presentation.docs.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.auth.presentation.docs.request.SendEmailRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.request.SignInRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.request.SignUpRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.request.VerifyCodeForFindIdRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.request.VerifyTokenForFindIdRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.request.VerifyTokenForResetPasswordRequestDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.LogOutResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.RefreshResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.SendFindIdEmailResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.SendResetPasswordEmailResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.SignInResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.SignUpResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.VerifyCodeForFindIdResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.VerifyTokenForFindIdResponseDoc;
import com.process.sh4re.domain.auth.presentation.docs.response.VerifyTokenForResetPasswordResponseDoc;
import com.process.sh4re.domain.auth.presentation.dto.SendEmailDto;
import com.process.sh4re.domain.auth.presentation.dto.SignInDto;
import com.process.sh4re.domain.auth.presentation.dto.SignUpDto;
import com.process.sh4re.domain.auth.presentation.dto.VerifyCodeForFindIdDto;
import com.process.sh4re.domain.auth.presentation.dto.VerifyTokenForFindIdDto;
import com.process.sh4re.domain.auth.presentation.dto.VerifyTokenForResetPasswordDto;
import com.process.sh4re.domain.common.docs.response.ErrorResponseDoc;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

@Tag(name = "Auth API", description = "Auth 관련 API")
public interface AuthControllerDocument {

    @Operation(summary = "회원가입", description = "새로운 유저의 정보를 입력하여 회원가입을 수행합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "회원가입 성공",
                    content = @Content(schema = @Schema(implementation = SignUpResponseDoc.class))),
            @ApiResponse(responseCode = "409", description = "이미 존재하는 사용자입니다.",
                    content = @Content(schema = @Schema(implementation = ErrorResponseDoc.class)))
    })
    ResponseEntity<?> signUp(
            @RequestBody(
                    description = "회원가입 요청 정보",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SignUpRequestDoc.class))
            )
            SignUpDto.Request request
    );

    @Operation(summary = "로그인", description = "아이디와 비밀번호로 로그인합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "로그인 성공",
                    content = @Content(schema = @Schema(implementation = SignInResponseDoc.class)))
    })
    ResponseEntity<?> signIn(
            @RequestBody(
                    description = "로그인 요청 정보",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SignInRequestDoc.class))
            )
            SignInDto.Request request,
            @Parameter(hidden = true) HttpServletResponse response
    );

    @Operation(summary = "로그아웃", description = "로그아웃을 수행합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "로그아웃 성공",
                    content = @Content(schema = @Schema(implementation = LogOutResponseDoc.class)))
    })
    ResponseEntity<?> logOut();

    @Operation(summary = "비밀번호 재설정 이메일 발송", description = "비밀번호 재설정 URL을 이메일로 발송합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "이메일 발송 성공",
                    content = @Content(schema = @Schema(implementation = SendResetPasswordEmailResponseDoc.class)))
    })
    ResponseEntity<?> sendEmailForResetPassword(
            @RequestBody(
                    description = "이메일 발송 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SendEmailRequestDoc.class))
            )
            SendEmailDto.Request request
    );

    @Operation(summary = "비밀번호 재설정", description = "토큰 검증 후 비밀번호를 재설정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "비밀번호 재설정 성공",
                    content = @Content(schema = @Schema(implementation = VerifyTokenForResetPasswordResponseDoc.class)))
    })
    ResponseEntity<?> verifyTokenForResetPassword(
            @RequestBody(
                    description = "비밀번호 재설정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = VerifyTokenForResetPasswordRequestDoc.class))
            )
            VerifyTokenForResetPasswordDto.Request request
    );

    @Operation(summary = "아이디 찾기 이메일 발송", description = "아이디 찾기 인증 코드를 이메일로 발송합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "이메일 발송 성공",
                    content = @Content(schema = @Schema(implementation = SendFindIdEmailResponseDoc.class)))
    })
    ResponseEntity<?> sendEmailForFindId(
            @RequestBody(
                    description = "이메일 발송 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = SendEmailRequestDoc.class))
            )
            SendEmailDto.Request request
    );

    @Operation(summary = "아이디 찾기 인증 코드 검증", description = "이메일로 받은 인증 코드를 검증합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "인증 코드 검증 성공",
                    content = @Content(schema = @Schema(implementation = VerifyCodeForFindIdResponseDoc.class)))
    })
    ResponseEntity<?> verifyCodeForFindId(
            @RequestBody(
                    description = "인증 코드 검증 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = VerifyCodeForFindIdRequestDoc.class))
            )
            VerifyCodeForFindIdDto.Request request
    );

    @Operation(summary = "아이디 찾기 인증 토큰 검증", description = "아이디 찾기 인증 토큰을 검증합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "인증 토큰 검증 성공",
                    content = @Content(schema = @Schema(implementation = VerifyTokenForFindIdResponseDoc.class)))
    })
    ResponseEntity<?> verifyTokenForFindId(
            @RequestBody(
                    description = "인증 토큰 검증 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = VerifyTokenForFindIdRequestDoc.class))
            )
            VerifyTokenForFindIdDto.Request request
    );

    @Operation(summary = "토큰 재발급", description = "Refresh 토큰으로 Access 토큰을 재발급합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "토큰 재발급 성공",
                    content = @Content(schema = @Schema(implementation = RefreshResponseDoc.class)))
    })
    ResponseEntity<?> refresh(
            @AuthenticationPrincipal AuthUser authUser
    );
}
