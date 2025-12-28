package com.process.sh4re.domain.auth.jwt;

import com.process.sh4re.domain.auth.domain.enums.TokenStatus;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.global.exception.ApplicationException;
import com.process.sh4re.global.exception.UnAuthorizedException;
import com.process.sh4re.global.security.UserPrincipal;
import com.process.sh4re.global.tenant.TenantContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class JwtUtil {
    private final JwtTokenProvider jwtTokenProvider;

    public void authenticateUser(HttpServletRequest request) {
        String jwt = extractTokenOrThrow(request);
        validateTokenStatus(jwtTokenProvider.validateToken(jwt));

        setAuthentication(request, jwt);
        setTenantDb(jwt);
    }

    private void setAuthentication(HttpServletRequest request, String jwt) {
//        String username = jwtTokenProvider.extractUsername(jwt);
//        UserDetails userDetails = customUserDetailService.loadUserByUsername(username);
//        UsernamePasswordAuthenticationToken auth =
//                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//        SecurityContextHolder.getContext().setAuthentication(auth);

        String username = jwtTokenProvider.extractUsername(jwt);
        Long userId = jwtTokenProvider.extractUserId(jwt);
        User user = User.builder()
                .userId(userId)
                .userUsername(username)
                .userRole(jwtTokenProvider.extractRoleFromJwt(jwt))  // JWT에서 role 추출
                .build();

        UserPrincipal userPrincipal = new UserPrincipal(user);

        // Authentication 생성
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        userPrincipal,
                        null,
                        userPrincipal.getAuthorities()
                );
        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContextHolder.getContext().setAuthentication(auth);
    }


    private void setTenantDb(String jwt) {
        String tenantId = jwtTokenProvider.extractTenantId(jwt);
        TenantContext.setTenantId(tenantId);
    }

    private String extractTokenOrThrow(HttpServletRequest request) {
        String token = getJwtFromRequest(request);
        if (!StringUtils.hasText(token)) {
            throw ApplicationException.of(AuthStatusCode.EMPTY_JWT.getHttpStatus());
        }
        return token;
    }

    private void validateTokenStatus(TokenStatus status) {
        if (status == TokenStatus.EXPIRED) {
            throw ApplicationException.of(AuthStatusCode.EXPIRED_JWT.getHttpStatus());
        } else if (status == TokenStatus.INVALID) {
            throw ApplicationException.of(AuthStatusCode.INVALID_JWT.getHttpStatus());
        }
    }

    public String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public String getRefreshTokenFromRequest(HttpServletRequest request) {
        String refreshToken = null;
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("refreshToken")) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        if (refreshToken == null) throw UnAuthorizedException.of(AuthStatusCode.INVALID_JWT.getHttpStatus());
        return refreshToken;
    }

    public void validateRefreshToken(String refreshToken) {
        if (jwtTokenProvider.validateToken(refreshToken) != TokenStatus.AUTHENTICATED) {
            throw UnAuthorizedException.of(AuthStatusCode.INVALID_JWT.getHttpStatus());
        }

        String username = jwtTokenProvider.extractUsername(refreshToken);
//        if (!refreshTokenService.isRefreshTokenValid(username, refreshToken)) {
        if(true) {
            throw UnAuthorizedException.of(AuthStatusCode.INVALID_JWT.getHttpStatus());
        }
    }

    public String generateNewRefreshToken(User user, String tenantId) {
//                refreshTokenService.saveOrUpdateRefreshToken(user.getUserUsername(), newRefreshToken);
        return jwtTokenProvider.generateRefreshToken(user, tenantId);
    }
}