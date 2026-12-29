package com.luisbaquiax.estudianteasignacion.auth.domain.models;

public record UserAccount(Long id, String username, String passwordHash, Role role) {
}
