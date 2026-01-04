package com.process.sh4re.domain.auth.infrastructure.security.jwt;

import com.process.sh4re.domain.auth.exception.unauthorized.AuthenticationFailedException;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    // 토큰이 없으면 filter 생략
    @Override
    protected boolean shouldNotFilter(@NonNull HttpServletRequest request) {
        String token = jwtUtil.getJwtFromRequest(request);
        return token == null;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws IOException, ServletException { // doFilterInternal은 ServletException을 던질 수 있음
        // jwt 검증만 포함한 try-catch
        try {
            jwtUtil.authenticateUser(request);
            filterChain.doFilter(request, response);
        } catch (AuthenticationException ex) {
            SecurityContextHolder.clearContext();
            TenantContext.clear();
            throw ex;
        } catch (Exception ex) {
            SecurityContextHolder.clearContext();
            TenantContext.clear();
            throw new BadCredentialsException("JWT authentication failed", ex);
        } finally {
            TenantContext.clear();
        }
    }
}
