package com.process.sh4re.domain.auth.infrastructure.security;

import java.util.function.Supplier;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.auth.infrastructure.security.SecurityPathConfig.EndpointConfig;

public class AuthorityChecker {
    private static final String ROLE_PREFIX = "ROLE_";

// 권한 확인 흐름:
// ADMIN 권한은 모든 엔드포인트 접근 가능
// 인증 불필요 엔드포인트는 모두 허용
// 특정 Role 지정된 경우 해당 Role 확인
// 인증만 필요한 경우 인증 여부만 확인
    public static AuthorizationDecision check(
            Supplier<Authentication> auth,
            RequestAuthorizationContext context,
            EndpointConfig endpoint
    ) {
        Authentication authentication = auth.get();
        
        // 1. ADMIN은 모든 엔드포인트 접근 가능
        if (hasAdminRole(authentication)) {
            return new AuthorizationDecision(true);
        }
        
        // 2. 인증 불필요 엔드포인트 (public)
        if (!endpoint.getIsAuthenticated()) {
            return new AuthorizationDecision(true);
        }
        
        // 3. 특정 Role 필요
        if (!endpoint.getRoles().isEmpty()) {
            return new AuthorizationDecision(hasRequiredRole(authentication, endpoint));
        }
        
        // 4. 인증만 필요 (Role 무관)
        return new AuthorizationDecision(isAuthenticated(authentication));
    }

    private static boolean hasAdminRole(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(ROLE_PREFIX + Role.ADMIN.name()));
    }

    private static boolean hasRequiredRole(Authentication authentication, EndpointConfig endpoint) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(userRole -> endpoint.getRoles().stream()
                        .map(role -> ROLE_PREFIX + role.name())
                        .anyMatch(requiredRole -> requiredRole.equals(userRole)));
    }

    private static boolean isAuthenticated(Authentication authentication) {
        return !(authentication instanceof AnonymousAuthenticationToken);
    }
}
