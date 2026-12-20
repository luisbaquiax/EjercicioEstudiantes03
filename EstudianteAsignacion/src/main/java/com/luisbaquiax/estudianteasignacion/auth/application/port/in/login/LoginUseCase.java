package com.luisbaquiax.estudianteasignacion.auth.application.port.in.login;

public interface LoginUseCase {

    LoginResult execute(LoginCommand command);
}
