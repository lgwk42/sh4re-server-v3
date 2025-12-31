package com.process.sh4re.domain.auth.jwt;

import com.process.sh4re.domain.auth.domain.enums.TokenStatus;
import com.process.sh4re.domain.school.usecase.SchoolUseCase;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class JwtUtil {
//    private final UserDetailsService customUserDetailService;
    private final JwtTokenProvider jwtTokenProvider;
    private final SchoolUseCase schoolService;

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
    }

    private void setTenantDb(String jwt) {
        Long schoolId = jwtTokenProvider.extractSchoolId(jwt);
//        School school = schoolService.findById(schoolId)
//                .orElseThrow(() -> ApplicationException.of(SchoolStatusCode.SCHOOL_NOT_FOUND.getHttpStatus()));
//        TenantContext.setTenantId(school.getSchoolTenantId());
    }

    private String extractTokenOrThrow(HttpServletRequest request) {
        String token = jwtTokenProvider.getJwtFromRequest(request);
        if (!StringUtils.hasText(token)) {
//            throw ApplicationException.of(AuthStatusCode.EMPTY_JWT.getHttpStatus());
        }
        return token;
    }

    private void validateTokenStatus(TokenStatus status) {
        if (status == TokenStatus.EXPIRED) {
//            throw ApplicationException.of(AuthStatusCode.EXPIRED_JWT.getHttpStatus());
        } else if (status == TokenStatus.INVALID) {
//            throw ApplicationException.of(AuthStatusCode.INVALID_JWT.getHttpStatus());
        }
    }
}