package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import java.time.Instant;

public interface TokenIssuer {

    IssuedToken issue(UserAccount account);

    record IssuedToken(String value, Instant expiresAt) {
    }
}
