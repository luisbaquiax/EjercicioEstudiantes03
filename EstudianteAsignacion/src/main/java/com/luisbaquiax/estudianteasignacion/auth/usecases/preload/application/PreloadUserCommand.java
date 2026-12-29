package com.luisbaquiax.estudianteasignacion.auth.usecases.preload.application;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.RoleName;

public record PreloadUserCommand(String username, String password, RoleName role) {

    /** Omite la contraseña para que no aparezca en los logs. */
    @Override
    public String toString() {
        return "PreloadUserCommand[username=" + username + ", role=" + role + "]";
    }
}
