package com.luisbaquiax.estudianteasignacion.auth.application.port.in.login;

import java.time.Instant;

public record LoginResult(String token, Instant expiresAt) {
}
