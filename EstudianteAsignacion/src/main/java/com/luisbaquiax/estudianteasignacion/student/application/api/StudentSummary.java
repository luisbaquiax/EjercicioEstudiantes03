package com.luisbaquiax.estudianteasignacion.student.application.api;

public record StudentSummary(
        Long id,
        String carne,
        String nombre,
        String correo
) {
}
