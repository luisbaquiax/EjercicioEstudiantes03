package com.luisbaquiax.estudianteasignacion.shared.application.api.security;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Duration;
import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Propiedades {@code app.security.jwt.*}.
 *
 * @param secret     texto UTF-8 de al menos 32 bytes para firmar con HS256
 * @param issuer     claim {@code iss}, que también se exige al validar
 * @param expiration vigencia del token, por ejemplo {@code 1h}
 */
@Validated
@ConfigurationProperties(prefix = "app.security.jwt")
public record JwtProperties(
        @NotBlank String secret,
        @NotBlank String issuer,
        @NotNull @DurationMin(minutes = 1) Duration expiration) {

    /** Omite la clave para que no aparezca en los logs. */
    @Override
    public String toString() {
        return "JwtProperties[issuer=" + issuer + ", expiration=" + expiration + "]";
    }
}
