package com.process.sh4re.domain.auth.infrastructure.security.jwt;

import com.process.sh4re.domain.auth.domain.enums.TokenStatus;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenEmptyException;
import com.process.sh4re.domain.auth.exception.unauthorized.JwtExpiredAuthenticationException;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenExpiredException;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenInvalidException;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class JwtUtil {
    private final JwtTokenProvider jwtTokenProvider;

    public static AuthUser getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        Object principal = authentication.getPrincipal();
        if (principal instanceof AuthUser authUser) {
            return authUser;
        }

        return null;
    }

    public void authenticateUser(HttpServletRequest request) {
        String jwt = extractTokenOrThrow(request);
        validateTokenStatus(jwtTokenProvider.validateToken(jwt));

        setAuthentication(request, jwt);
        setTenantDb(jwt);
    }

    private void setAuthentication(HttpServletRequest request, String jwt) {

        String username = jwtTokenProvider.extractUsername(jwt);
        Long userId = jwtTokenProvider.extractUserId(jwt);
        User user = User.builder()
                .id(userId)
                .username(username)
                .role(jwtTokenProvider.extractRoleFromJwt(jwt))  // JWT에서 role 추출
                .build();

        AuthUser authUser = new AuthUser(user.getId(), user.getRole());

        // Authentication 생성
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                    authUser,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_" + authUser.role().name()))
                );
        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContextHolder.getContext().setAuthentication(auth);
    }


    private void setTenantDb(String jwt) {
        String tenantId = jwtTokenProvider.extractTenantId(jwt);
        TenantContext.set(tenantId);
    }

    private String extractTokenOrThrow(HttpServletRequest request) {
        String token = getJwtFromRequest(request);
        if (!StringUtils.hasText(token)) {
            throw new TokenEmptyException();
        }
        return token;
    }

    private void validateTokenStatus(TokenStatus status) {
        if (status == TokenStatus.EXPIRED) {
            throw new TokenExpiredException();
        } else if (status == TokenStatus.INVALID) {
            throw new TokenInvalidException();
        }
    }

    public String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}