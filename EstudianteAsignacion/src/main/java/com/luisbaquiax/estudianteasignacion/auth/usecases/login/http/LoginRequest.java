package com.luisbaquiax.estudianteasignacion.auth.usecases.login.http;

import jakarta.validation.constraints.NotBlank;

record LoginRequest(
        @NotBlank(message = "es obligatorio") String username,
        @NotBlank(message = "es obligatorio") String password) {

    /** Omite la contraseña para que no aparezca en los logs. */
    @Override
    public String toString() {
        return "LoginRequest[username=" + username + "]";
    }
}
