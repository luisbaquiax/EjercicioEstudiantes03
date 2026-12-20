package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.listcoursestudents;

import java.time.LocalDate;

public record CourseStudentResponse(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
