package com.luisbaquiax.estudianteasignacion.auth.domain;

import java.util.Set;

public record UserAccount(
        Long id,
        String username,
        String passwordHash,
        Role role,
        Set<String> permissions
) {
}
