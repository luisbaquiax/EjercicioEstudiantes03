package com.luisbaquiax.estudianteasignacion.auth.usecases.login.application;

import java.time.Instant;

public record LoginResult(String token, Instant expiresAt) {
}
