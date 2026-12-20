package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

public interface PasswordHasher {

    String hash(String password);

    boolean matches(String password, String hash);

    /** Iguala el tiempo de respuesta cuando el usuario no existe. */
    void simulateMatch(String password);
}
