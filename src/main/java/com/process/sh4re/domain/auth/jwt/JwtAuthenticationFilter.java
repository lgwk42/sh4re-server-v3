package com.process.sh4re.domain.auth.jwt;

import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import com.process.sh4re.global.tenant.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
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
        } catch (Exception e) {
            log.error("Authentication failed: {}", e.getMessage());
            SecurityContextHolder.clearContext();
            TenantContext.clear();
            jwtAuthenticationEntryPoint.commence(request, response,
                    new BadCredentialsException("Invalid token", e));
            return;
        }

        try {
            filterChain.doFilter(request, response);
        }
        finally {
            TenantContext.clear();
        }
    }
}
