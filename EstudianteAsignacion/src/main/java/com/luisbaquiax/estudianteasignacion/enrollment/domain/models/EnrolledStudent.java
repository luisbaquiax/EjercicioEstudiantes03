package com.luisbaquiax.estudianteasignacion.enrollment.domain.models;

import java.time.LocalDate;

public record EnrolledStudent(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
