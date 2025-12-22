package com.process.sh4re.domain.auth.usecase;

import com.process.sh4re.domain.auth.dto.*;
import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
import com.process.sh4re.domain.school.usecase.SchoolUseCase;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.global.tenant.TenantContext;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.school.statuscode.SchoolStatusCode;
import com.process.sh4re.global.exception.AuthException;
import com.process.sh4re.global.exception.SchoolException;
import com.process.sh4re.domain.auth.jwt.JwtTokenProvider;
import com.process.sh4re.global.security.UserPrincipal;

@Service
@Transactional(transactionManager = "mainTransactionManager")
@RequiredArgsConstructor
public class AuthUseCase {
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserUseCase userUseCase;
    private final SchoolUseCase schoolUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;
    private final ClassPlacementUseCase classPlacementUseCase;
    private final UserAuthenticationHolder holder;
    @Value("${cookie.domain:localhost}")
    private String COOKIE_DOMAIN;
    @Value("${cookie.secure:false}")
    private boolean COOKIE_SECURE;
    @Value("${cookie.same-site:Lax}")
    private String COOKIE_SAME_SITE;
    private static final String COOKIE_PATH = "/";
    private static final int COOKIE_MAX_AGE = 60 * 60 * 60 * 24 * 30;

    private Cookie createCookie(String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setDomain(COOKIE_DOMAIN);
        cookie.setPath(COOKIE_PATH);
        cookie.setMaxAge(COOKIE_MAX_AGE);
        cookie.setSecure(COOKIE_SECURE);
        cookie.setHttpOnly(true);
        return cookie;
    }

    public LoginResponse login(LoginRequest loginRequest, HttpServletResponse response) {
        // 인증 시도
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.username(),
                        loginRequest.password()
                )
        );

        // 인증 성공 시 SecurityContext에 저장
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // user 정보 불러오기
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        User user = userPrincipal.getUser();

        // 토큰 생성
        String accessToken = jwtTokenProvider.generateAccessToken(user);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user);

        // refreshToken 저장
        refreshTokenUseCase.saveOrUpdateRefreshToken(user.getUsername(), refreshToken);

        // 쿠키 설정
        Cookie refreshCookie = createCookie("refreshToken", refreshToken);
        response.addCookie(refreshCookie);

        // 응답 객체 생성 및 반환
        return new LoginResponse(accessToken);
    }

    public RegisterResponse registerUser(RegisterRequest registerRequest) {
        // Check if username already exists
        userUseCase.validateUsername(registerRequest.username());

        // Find School. If it doesn't exist, throw an error.
        School school = schoolUseCase
                .findByCode(registerRequest.schoolCode())
                .orElseThrow(() -> SchoolException.of(SchoolStatusCode.SCHOOL_NOT_FOUND));

        // Create User Entity
        User user = registerRequest.toUserEntity(passwordEncoder, school);

        // Save the user (register)
        userUseCase.save(user);

        // Create ClassPlacement Entity
        ClassPlacement classPlacement = registerRequest.toClassPlacement(
                user.getId()
        );

        // Set Tenant ID
        TenantContext.setTenantId(user.getSchool().getTenantId());

        // Save the classPlacement
        classPlacementUseCase.save(classPlacement);

        // return response
        return new RegisterResponse(user.getId());
    }

    public RefreshTokenResponse refreshToken(HttpServletRequest request, HttpServletResponse response) {
        // 1. 쿠키에서 Refresh Token 꺼내기
        String refreshToken = jwtTokenProvider.getRefreshTokenFromRequest(request);

        // 2. Refresh Token 검증
        jwtTokenProvider.validateRefreshToken(refreshToken);

        // 3. 유저 추출
        String username = jwtTokenProvider.extractUsername(refreshToken);
        User user = userUseCase
                .findByUsername(username)
                .orElseThrow(() -> AuthException.of(AuthStatusCode.INVALID_JWT));

        // 3. 새 Access Token 발급
        String newAccessToken = jwtTokenProvider.generateAccessToken(user);

        // 4. 새 Refresh Token 발급 & 쿠키에 저장
        String newRefreshToken = jwtTokenProvider.generateNewRefreshToken(user);
        response.addCookie(createCookie("refreshToken", newRefreshToken));

        return new RefreshTokenResponse(newAccessToken);
    }

    public void logout(UserDetails userDetails) {
        refreshTokenUseCase.deleteByUsername(userDetails.getUsername());
    }

    public void resetPassword(ResetPasswordRequest resetPasswordReq) {
        User user = holder.current();
        if (passwordEncoder.matches(resetPasswordReq.password(), user.getPassword())) {
            user.setPassword(passwordEncoder.encode(resetPasswordReq.newPassword()));
            userUseCase.save(user);
        } else {
            throw AuthException.of(AuthStatusCode.WRONG_CURRENT_PASSWORD);
        }
    }
}
