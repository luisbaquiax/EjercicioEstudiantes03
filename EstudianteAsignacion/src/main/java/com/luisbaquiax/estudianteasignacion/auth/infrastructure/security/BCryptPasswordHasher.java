package com.luisbaquiax.estudianteasignacion.auth.infrastructure.security;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IPasswordHasher;
import java.util.UUID;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
class BCryptPasswordHasher implements IPasswordHasher {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final String decoyHash = encoder.encode(UUID.randomUUID().toString());

    @Override
    public String hash(String password) {
        return encoder.encode(password);
    }

    @Override
    public boolean matches(String password, String hash) {
        return encoder.matches(password, hash);
    }

    @Override
    public void simulateMatch(String password) {
        encoder.matches(password, decoyHash);
    }
}
