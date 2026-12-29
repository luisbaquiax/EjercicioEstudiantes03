package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.UserAccount;
import java.time.Instant;

public interface ITokenIssuer {

    IssuedToken issue(UserAccount account);

    record IssuedToken(String value, Instant expiresAt) {
    }
}
