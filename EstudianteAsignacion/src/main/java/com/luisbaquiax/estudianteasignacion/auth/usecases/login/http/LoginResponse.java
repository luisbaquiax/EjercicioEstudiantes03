package com.luisbaquiax.estudianteasignacion.auth.usecases.login.http;

import java.time.Instant;

record LoginResponse(String accessToken, String tokenType, Instant expiresAt) {
}
