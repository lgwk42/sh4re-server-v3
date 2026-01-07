package com.process.sh4re.domain.auth.infrastructure.security;

import com.process.sh4re.domain.user.domain.enums.Role;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

/**
 * Configuration class that defines security path patterns for the application.
 * This class centralizes the management of which endpoints require authentication
 * and which ones are publicly accessible.
 */
@Configuration
public class SecurityPathConfig {
    private static final List<Role> student = List.of(Role.STUDENT, Role.TEACHER);
    private static final List<Role> teacher = List.of(Role.TEACHER);
    private static final List<Role> admin = List.of(Role.ADMIN);

    /**
     * Class representing an endpoint with its HTTP method.
     */
    @Getter
    public static class EndpointConfig {
        private final String pattern;
        private final HttpMethod method;
        private final Boolean isAuthenticated;
        private final List<Role> roles;

        public EndpointConfig(String pattern, HttpMethod method, Boolean isAuthenticated, List<Role> roles) {
            this.pattern = pattern;
            this.method = method;
            this.isAuthenticated = isAuthenticated;
            this.roles = roles;
        }

        public EndpointConfig(String pattern, HttpMethod method, Boolean isAuthenticated) {
            this.pattern = pattern;
            this.method = method;
            this.isAuthenticated = isAuthenticated;
            this.roles = new ArrayList<>();
        }

        public EndpointConfig(String pattern, HttpMethod method) {
            this.pattern = pattern;
            this.method = method;
            this.isAuthenticated = false;
            this.roles = new ArrayList<>();
        }

        public EndpointConfig(String pattern) {
            this.pattern = pattern;
            this.method = null;
            this.isAuthenticated = false;
            this.roles = new ArrayList<>();
        }
    }

    /**
     * Array of endpoint patterns that are accessible without authentication.
     * For endpoints where the HTTP method is not specified, all methods are allowed.
     * For endpoints that whether it is authenticated is not specified, it's considered public endpoint.
     * For endpoints that roles are not specified, any roles are allowed.
     */
    public static final EndpointConfig[] endpointConfigs = new EndpointConfig[]{
            // Docs
            new EndpointConfig("/api-docs/**"),
            new EndpointConfig("/api-docs"),
            new EndpointConfig("/swagger-ui/**"),
            new EndpointConfig("/swagger-ui.html"),
            // Auth
            new EndpointConfig("/api/auth/signin", HttpMethod.POST),
            new EndpointConfig("/api/auth/signup", HttpMethod.POST),
            new EndpointConfig("/api/auth/refresh", HttpMethod.POST),
            new EndpointConfig("/api/auth/reset-password", HttpMethod.POST, true),
            new EndpointConfig("/api/auth/logout", HttpMethod.POST, true),
            // Test
            new EndpointConfig("/api/test/public"),
            new EndpointConfig("/api/test/student", HttpMethod.GET, true),
            new EndpointConfig("/api/test/teacher", HttpMethod.GET, true, teacher),
            // User
            new EndpointConfig("/api/users/me", HttpMethod.GET, true),
            new EndpointConfig("/api/users/theme", HttpMethod.PATCH, true),
            new EndpointConfig("/api/users/{id}", HttpMethod.GET, true),
            // User Management
            new EndpointConfig("/api/users/management/students", HttpMethod.GET, true, teacher),
            new EndpointConfig("/api/users/management/students", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/users/management/students", HttpMethod.PATCH, true, teacher),
            // Subject
            new EndpointConfig("/api/subjects", HttpMethod.GET, true),
            new EndpointConfig("/api/subjects", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/subjects", HttpMethod.PATCH, true, teacher),
            new EndpointConfig("/api/subjects", HttpMethod.DELETE, true, teacher),
            // Announcements
            new EndpointConfig("/api/announcements", HttpMethod.GET, true),
            new EndpointConfig("/api/announcements", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/announcements/{announcementId}", HttpMethod.GET, true),
            new EndpointConfig("/api/announcements/{announcementId}", HttpMethod.PATCH, true, teacher),
            new EndpointConfig("/api/announcements/{announcementId}", HttpMethod.DELETE, true, teacher),
            // Codes
            new EndpointConfig("/api/codes", HttpMethod.GET, true),
            new EndpointConfig("/api/codes", HttpMethod.POST, true),
            new EndpointConfig("/api/codes/{codeId}", HttpMethod.GET, true),
            new EndpointConfig("/api/codes/{codeId}", HttpMethod.PATCH, true),
            new EndpointConfig("/api/codes/{codeId}", HttpMethod.DELETE, true),
            new EndpointConfig("/api/codes/{codeId}/like", HttpMethod.POST, true),
            // Handouts
            new EndpointConfig("/api/handouts", HttpMethod.GET, true),
            new EndpointConfig("/api/handouts", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/handouts/{handoutId}", HttpMethod.GET, true),
            new EndpointConfig("/api/handouts/{handoutId}", HttpMethod.PATCH, true, teacher),
            new EndpointConfig("/api/handouts/{handoutId}", HttpMethod.DELETE, true, teacher),
            // Units
            new EndpointConfig("/api/units", HttpMethod.GET, true),
            new EndpointConfig("/api/units/{id}", HttpMethod.GET, true),
            new EndpointConfig("/api/units", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/units", HttpMethod.PATCH, true, teacher),
            new EndpointConfig("/api/units", HttpMethod.DELETE, true, teacher),
            // Assignments
            new EndpointConfig("/api/assignments", HttpMethod.GET, true),
            new EndpointConfig("/api/assignments", HttpMethod.POST, true, teacher),
            new EndpointConfig("/api/assignments", HttpMethod.PATCH, true, teacher),
            new EndpointConfig("/api/assignments", HttpMethod.DELETE, true, teacher),
            // Swagger
            new EndpointConfig("/swagger-ui.html"),
            new EndpointConfig("/api-docs"),
    };
}
