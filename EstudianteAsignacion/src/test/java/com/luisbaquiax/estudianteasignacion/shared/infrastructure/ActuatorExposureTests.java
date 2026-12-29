package com.luisbaquiax.estudianteasignacion.shared.infrastructure;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.luisbaquiax.estudianteasignacion.shared.application.api.security.JwtProperties;
import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.CorrelationIdFilter;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.test.web.servlet.MockMvc;

/** Requiere PostgreSQL, como EstudianteAsignacionApplicationTests. */
@SpringBootTest
@AutoConfigureMockMvc
class ActuatorExposureTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private JwtEncoder encoder;

    @Autowired
    private JwtProperties properties;

    @Test
    void healthIsPublicAndHidesDetails() throws Exception {
        mvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(content().json("{\"status\":\"UP\"}", true))
                .andExpect(header().exists(CorrelationIdFilter.HEADER));
    }

    @Test
    void otherEndpointsAreNotExposedEvenWithToken() throws Exception {
        String bearer = "Bearer " + adminToken();
        for (String path : List.of("/actuator", "/actuator/env", "/actuator/info"))
            mvc.perform(get(path).header(HttpHeaders.AUTHORIZATION, bearer))
                    .andExpect(status().isNotFound());
    }

    private String adminToken() {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(properties.issuer())
                .issuedAt(now)
                .expiresAt(now.plusSeconds(300))
                .subject("prueba")
                .claim("roles", List.of("ADMIN"))
                .claim("permissions", List.of("courses:write"))
                .build();
        return encoder.encode(JwtEncoderParameters.from(
                        JwsHeader.with(MacAlgorithm.HS256).build(),
                        claims))
                .getTokenValue();
    }
}
