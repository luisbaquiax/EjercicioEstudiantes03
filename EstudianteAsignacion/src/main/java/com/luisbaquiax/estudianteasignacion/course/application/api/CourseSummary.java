package com.luisbaquiax.estudianteasignacion.course.application.api;

public record CourseSummary(
        Long id,
        String codigo,
        String nombre,
        int cupo
) {
}
