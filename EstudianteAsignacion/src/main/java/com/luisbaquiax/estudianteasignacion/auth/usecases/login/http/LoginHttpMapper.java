package com.luisbaquiax.estudianteasignacion.auth.usecases.login.http;

import com.luisbaquiax.estudianteasignacion.auth.usecases.login.application.LoginCommand;
import com.luisbaquiax.estudianteasignacion.auth.usecases.login.application.LoginResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class LoginHttpMapper {

    private LoginHttpMapper() {
    }

    static LoginCommand toCommand(LoginRequest request) {
        return new LoginCommand(request.username(), request.password());
    }

    static LoginResponse toResponse(LoginResult result) {
        return new LoginResponse(result.token(), "Bearer", result.expiresAt());
    }
}
