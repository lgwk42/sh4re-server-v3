package com.process.sh4re.domain.auth.jwt;

import java.util.function.Supplier;

import com.process.sh4re.domain.auth.domain.Role;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.stereotype.Component;
import com.process.sh4re.global.config.SecurityPathConfig.EndpointConfig;

@Component
public class AuthorityChecker {
    public static AuthorizationDecision check(
            Supplier<Authentication> auth,
            RequestAuthorizationContext context,
            EndpointConfig endpoint
    ) {
        boolean isAdmin = auth.get().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(Role.ADMIN.getAuthority()));
        if (isAdmin) return new AuthorizationDecision(true);
        if (!endpoint.getIsAuthenticated()) {
            return new AuthorizationDecision(true); // permitAll
        } else if (!endpoint.getRoles().isEmpty()) {
            boolean hasRole = auth.get().getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .anyMatch(role -> endpoint.getRoles().stream()
                            .map(Enum::name)
                            .map(r -> "ROLE_" + r)
                            .anyMatch(r -> r.equals(role)));
            return new AuthorizationDecision(hasRole);
        } else {
            return new AuthorizationDecision(!(auth.get() instanceof AnonymousAuthenticationToken));
        }
    }

    ;
}
