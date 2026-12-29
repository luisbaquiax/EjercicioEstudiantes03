package com.luisbaquiax.estudianteasignacion.course.usecases.register.http;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.luisbaquiax.estudianteasignacion.course.usecases.register.application.RegisterCourseResult;
import com.luisbaquiax.estudianteasignacion.course.usecases.register.application.RegisterCourseUseCase;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security.JwtConfig;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security.ProblemAccessDeniedHandler;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security.ProblemAuthenticationEntryPoint;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security.ProblemDetailWriter;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security.SecurityConfig;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.TimeConfig;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error.ProblemDetailFactory;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

/**
 * Recorre la cadena de seguridad real con tokens firmados en la prueba; no necesita base
 * de datos. Vive junto al endpoint porque este es de paquete.
 */
@WebMvcTest(
        controllers = RegisterCourseEndpoint.class,
        properties = {
                "app.security.jwt.secret=" + PermissionSecurityTests.SECRET,
                "app.security.jwt.issuer=" + PermissionSecurityTests.ISSUER,
                "app.security.jwt.expiration=1h"
        })
@Import({
        SecurityConfig.class,
        JwtConfig.class,
        ProblemAuthenticationEntryPoint.class,
        ProblemAccessDeniedHandler.class,
        ProblemDetailWriter.class,
        ProblemDetailFactory.class,
        TimeConfig.class
})
class PermissionSecurityTests {

    static final String SECRET = "clave-exclusiva-de-pruebas-0123456789";
    static final String ISSUER = "emisor-de-pruebas";

    private static final List<String> WRITE = List.of("courses:write");

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private RegisterCourseUseCase useCase;

    @Test
    void acceptsTokenWithPermission() throws Exception {
        when(useCase.execute(any())).thenReturn(new RegisterCourseResult(1L, "MAT1", "Mate", 30));

        register(token(SECRET, ISSUER, 3600, WRITE)).andExpect(status().isCreated());
    }

    @Test
    void rejectsTokenWithoutPermissionEvenForAdminRole() throws Exception {
        register(token(SECRET, ISSUER, 3600, List.of()))
                .andExpect(status().isForbidden())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.code").value("ACCESS_DENIED"));
        verifyNoInteractions(useCase);
    }

    @ParameterizedTest
    @ValueSource(strings = {"/api/students", "/api/students/1/courses"})
    void rejectsPermissionFromAnotherOperation(String route) throws Exception {
        mvc.perform(post(route).header(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + token(SECRET, ISSUER, 3600, WRITE)))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("ACCESS_DENIED"));
    }

    @Test
    void rejectsMissingToken() throws Exception {
        expectUnauthenticated(mvc.perform(post("/api/courses")));
    }

    @Test
    void rejectsExpiredToken() throws Exception {
        expectUnauthenticated(register(token(SECRET, ISSUER, -3600, WRITE)));
    }

    @Test
    void rejectsTokenFromAnotherIssuer() throws Exception {
        expectUnauthenticated(register(token(SECRET, "otro-emisor", 3600, WRITE)));
    }

    @Test
    void rejectsTokenSignedWithAnotherKey() throws Exception {
        String otherSecret = "otra-clave-de-pruebas-9876543210-abcdef";
        expectUnauthenticated(register(token(otherSecret, ISSUER, 3600, WRITE)));
    }

    private void expectUnauthenticated(ResultActions result) throws Exception {
        result.andExpect(status().isUnauthorized())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.code").value("UNAUTHENTICATED"));
        verifyNoInteractions(useCase);
    }

    private ResultActions register(String token) throws Exception {
        return mvc.perform(post("/api/courses")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"codigo\":\"MAT1\",\"nombre\":\"Mate\",\"cupo\":30}"));
    }

    private static String token(
            String secret,
            String issuer,
            long secondsToExpire,
            List<String> permissions) {

        Instant expiresAt = Instant.now().plusSeconds(secondsToExpire);
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(expiresAt.minusSeconds(3600))
                .expiresAt(expiresAt)
                .subject("prueba")
                .claim("roles", List.of("ADMIN"))
                .claim("permissions", permissions)
                .build();
        var key = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        return new NimbusJwtEncoder(new ImmutableSecret<>(key))
                .encode(JwtEncoderParameters.from(
                        JwsHeader.with(MacAlgorithm.HS256).build(),
                        claims))
                .getTokenValue();
    }
}
