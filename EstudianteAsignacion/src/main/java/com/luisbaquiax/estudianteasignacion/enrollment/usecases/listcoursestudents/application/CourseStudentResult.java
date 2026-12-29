package com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.application;

import java.time.LocalDate;

public record CourseStudentResult(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
