package com.process.sh4re.domain.auth.infrastructure.security;

import com.process.sh4re.domain.auth.infrastructure.security.jwt.SecurityExceptionHandler;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContextFilter;
import com.process.sh4re.global.infrastructure.multitenancy.policy.TenantValidationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.ExceptionTranslationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.web.cors.CorsConfigurationSource;

import com.process.sh4re.domain.auth.infrastructure.security.jwt.JwtAuthenticationEntryPoint;
import com.process.sh4re.domain.auth.infrastructure.security.jwt.JwtAuthenticationFilter;
import com.process.sh4re.domain.auth.infrastructure.security.SecurityPathConfig.EndpointConfig;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomAccessDeniedHandler accessDeniedHandler;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
        TenantContextFilter tenantContextFilter, TenantValidationFilter tenantValidationFilter,
        SecurityExceptionHandler securityExceptionHandler) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .csrf(AbstractHttpConfigurer::disable)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler)
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(tenantContextFilter, JwtAuthenticationFilter.class)
                .addFilterBefore(securityExceptionHandler, TenantContextFilter.class)
                .addFilterAfter(tenantValidationFilter, JwtAuthenticationFilter.class)
                .authorizeHttpRequests(authorize -> {
                    for (EndpointConfig endpoint : SecurityPathConfig.endpointConfigs) {
                        var matcher = createRequestMatcher(endpoint);
                        authorize.requestMatchers(matcher).access(
                                (auth, context) -> AuthorityChecker.check(auth, context, endpoint)
                        );
                    }
                    authorize.anyRequest().denyAll();
                });

        return http.build();
    }

    private PathPatternRequestMatcher createRequestMatcher(EndpointConfig endpoint) {
        return endpoint.getMethod() != null
                ? PathPatternRequestMatcher.withDefaults().matcher(endpoint.getMethod(), endpoint.getPattern())
                : PathPatternRequestMatcher.withDefaults().matcher(endpoint.getPattern());
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
