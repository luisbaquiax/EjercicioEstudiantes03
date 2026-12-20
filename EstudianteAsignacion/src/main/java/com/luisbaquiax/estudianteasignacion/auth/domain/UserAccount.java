package com.luisbaquiax.estudianteasignacion.auth.domain;

public record UserAccount(Long id, String username, String passwordHash, Role role) {
}
