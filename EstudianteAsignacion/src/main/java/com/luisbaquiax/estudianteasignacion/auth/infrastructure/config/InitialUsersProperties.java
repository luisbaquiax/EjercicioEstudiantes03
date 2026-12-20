package com.luisbaquiax.estudianteasignacion.auth.infrastructure.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/** Cuentas iniciales; sus credenciales llegan por variables de entorno. */
@Validated
@ConfigurationProperties(prefix = "app.security.initial-users")
public record InitialUsersProperties(
        @NotNull @Valid Credentials admin,
        @NotNull @Valid Credentials student) {

    public record Credentials(@NotBlank String username, @NotBlank String password) {

        /** Omite la contraseña para que no aparezca en los logs. */
        @Override
        public String toString() {
            return "Credentials[username=" + username + "]";
        }
    }
}
