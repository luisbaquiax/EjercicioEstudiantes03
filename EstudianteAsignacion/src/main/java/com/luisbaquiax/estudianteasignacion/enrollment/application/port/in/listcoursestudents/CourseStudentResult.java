package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents;

import java.time.LocalDate;

public record CourseStudentResult(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
