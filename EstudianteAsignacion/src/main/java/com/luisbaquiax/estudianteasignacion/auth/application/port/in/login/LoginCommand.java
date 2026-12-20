package com.luisbaquiax.estudianteasignacion.auth.application.port.in.login;

public record LoginCommand(String username, String password) {

    /** Omite la contraseña para que no aparezca en los logs. */
    @Override
    public String toString() {
        return "LoginCommand[username=" + username + "]";
    }
}
