package com.process.sh4re.domain.auth.statuscode;

import com.process.sh4re.domain.common.statuscode.ErrorCategory;
import com.process.sh4re.domain.common.statuscode.StatusCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

// 나중에 지우고 새로 쓰세요
@Getter
@RequiredArgsConstructor
public enum AuthStatusCode implements StatusCode {
    // 400
    WRONG_USERNAME_FORMAT("WRONG_USERNAME_FORMAT", "잘못된 아이디 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_EMAIL_FORMAT("WRONG_EMAIL_FORMAT", "잘못된 이메일 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_PASSWORD_FORMAT("WRONG_PASSWORD_FORMAT", "잘못된 비밀번호 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_NAME_FORMAT("WRONG_NAME_FORMAT", "잘못된 이름 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_GRADE_FORMAT("WRONG_GRADE_FORMAT", "잘못된 학년 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_CLASS_NUMBER_FORMAT("WRONG_CLASS_NUMBER_FORMAT", "잘못된 반 형식입니다.", ErrorCategory.BAD_REQUEST),
    WRONG_STUDENT_NUMBER_FORMAT("WRONG_STUDENT_NUMBER_FORMAT", "잘못된 번호 형식입니다.", ErrorCategory.BAD_REQUEST),

    // 401
    INVALID_JWT("INVALID_TOKEN", "유효하지 않은 JWT 토큰입니다.", ErrorCategory.UNAUTHORIZED),
    JWT_EXPIRED("EXPIRED_TOKEN", "만료된 JWT 토큰입니다.", ErrorCategory.UNAUTHORIZED),
    UNSUPPORTED_JWT("UNSUPPORTED_JWT", "지원되지 않는 JWT 토큰입니다.", ErrorCategory.UNAUTHORIZED),
    EMPTY_JWT("EMPTY_JWT", "JWT 토큰이 비어있습니다.", ErrorCategory.UNAUTHORIZED),
    JWT_CLAIMS_EMPTY("JWT_CLAIMS_EMPTY", "JWT 클레임이 비어있습니다.", ErrorCategory.UNAUTHORIZED),
    ACCOUNT_LOCKED("ACCOUNT_LOCKED", "계정이 잠겨 있습니다.", ErrorCategory.UNAUTHORIZED),
    ACCOUNT_DISABLED("ACCOUNT_DISABLED", "계정이 비활성화되었습니다.", ErrorCategory.UNAUTHORIZED),
    INVALID_CREDENTIALS("INVALID_CREDENTIALS", "아이디 또는 비밀번호가 일치하지 않습니다.", ErrorCategory.UNAUTHORIZED),
    WRONG_CURRENT_PASSWORD("WRONG_CURRENT_PASSWORD", "기존 비밀번호가 일치하지 않습니다.", ErrorCategory.UNAUTHORIZED),
    ALREADY_LOGGED_OUT_USER("ALREADY_LOGGED_OUT_USER", "이미 로그아웃된 계정입니다.", ErrorCategory.UNAUTHORIZED),
    AUTHENTICATION_FAILED("AUTHENTICATION_FAILED", "인증에 실패하였습니다.", ErrorCategory.UNAUTHORIZED),
    LOGIN_REQUIRED("LOGIN_REQUIRED", "로그인이 필요합니다.", ErrorCategory.UNAUTHORIZED),

    // 403
    PERMISSION_DENIED("PERMISSION_DENIED", "접근 권한이 없습니다.", ErrorCategory.FORBIDDEN),

    // 404
    USERNAME_NOT_FOUND("USERNAME_NOT_FOUND", "해당 아이디를 가진 유저가 존재하지 않습니다.", ErrorCategory.NOT_FOUND),
    EMAIL_NOT_FOUND("EMAIL_NOT_FOUND", "존재하지 않는 이메일입니다.", ErrorCategory.NOT_FOUND),
    INCORRECT_TENANT_ID("INCORRECT_TENANT_ID", "테넌트 아이디가 존재하지 않거나 잘못되었습니다.", ErrorCategory.NOT_FOUND),
    USER_NOT_FOUND("USER_NOT_FOUND", "존재하지 않는 유저입니다.", ErrorCategory.NOT_FOUND),

    // 409
    ALREADY_EXISTS_USERNAME("ALREADY_EXISTS_USERNAME", "해당 아이디를 가진 유저가 이미 존재합니다.", ErrorCategory.CONFLICT),
    ;

    private final String code;
    private final String message;
    private final ErrorCategory errorCategory;
}
