package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.in.web.login;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "es obligatorio") String username,
        @NotBlank(message = "es obligatorio") String password) {

    /** Omite la contraseña para que no aparezca en los logs. */
    @Override
    public String toString() {
        return "LoginRequest[username=" + username + "]";
    }
}
