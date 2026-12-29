package com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.http;

import java.time.LocalDate;

record CourseStudentResponse(
        Long id,
        String carne,
        String nombre,
        String correo,
        LocalDate fechaAsignacion
) {
}
