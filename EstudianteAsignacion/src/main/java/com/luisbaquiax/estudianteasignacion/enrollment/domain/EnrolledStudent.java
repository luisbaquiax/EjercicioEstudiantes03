package com.luisbaquiax.estudianteasignacion.enrollment.domain;

import java.time.LocalDate;

public record EnrolledStudent(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
