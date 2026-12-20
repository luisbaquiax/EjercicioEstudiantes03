package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.out.security;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.TokenIssuer;
import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import com.luisbaquiax.estudianteasignacion.shared.application.api.security.JwtProperties;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

/** Emite el JWT propio con el rol y sus permisos en claims separados. */
@Component
@RequiredArgsConstructor
public class JwtTokenIssuer implements TokenIssuer {

    private final JwtEncoder encoder;
    private final JwtProperties properties;
    private final Clock clock;

    @Override
    public IssuedToken issue(UserAccount account) {
        // Los claims de fecha tienen precisión de segundos.
        Instant now = clock.instant().truncatedTo(ChronoUnit.SECONDS);
        Instant expiresAt = now.plus(properties.expiration());

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(properties.issuer())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(account.username())
                .claim("roles", List.of(account.role().name().name()))
                .claim("permissions", List.copyOf(account.role().permissions()))
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = encoder
                .encode(JwtEncoderParameters.from(header, claims))
                .getTokenValue();
        return new IssuedToken(token, expiresAt);
    }
}
