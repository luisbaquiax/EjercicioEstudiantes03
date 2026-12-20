package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.in.web.login;

import java.time.Instant;

public record LoginResponse(String accessToken, String tokenType, Instant expiresAt) {
}
