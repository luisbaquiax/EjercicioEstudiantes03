package com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security;

import com.luisbaquiax.estudianteasignacion.shared.application.api.security.Permissions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

/** Única cadena de seguridad. Toda ruta es privada salvo las enumeradas aquí. */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final String LOGIN_ROUTE = "/api/auth/login";
    private static final String HEALTH_ROUTE = "/actuator/health";

    private static final String[] DOCUMENTATION_ROUTES = {
            "/v3/api-docs",
            "/v3/api-docs/swagger-config",
            "/swagger-ui.html",
            "/swagger-ui/**"
    };

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationConverter jwtAuthenticationConverter,
            ProblemAuthenticationEntryPoint entryPoint,
            ProblemAccessDeniedHandler accessDeniedHandler) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(HttpMethod.POST, LOGIN_ROUTE).permitAll()
                        .requestMatchers(HttpMethod.GET, DOCUMENTATION_ROUTES).permitAll()
                        .requestMatchers(HttpMethod.GET, HEALTH_ROUTE).permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/courses")
                        .hasAuthority(Permissions.COURSES_WRITE)
                        .requestMatchers(HttpMethod.POST, "/api/students")
                        .hasAuthority(Permissions.STUDENTS_WRITE)
                        .requestMatchers(HttpMethod.POST, "/api/students/{id}/courses")
                        .hasAuthority(Permissions.ENROLLMENTS_WRITE)
                        .anyRequest().authenticated())
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler(accessDeniedHandler))
                .oauth2ResourceServer(server -> server
                        .authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler(accessDeniedHandler)
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(jwtAuthenticationConverter)));
        return http.build();
    }
}
