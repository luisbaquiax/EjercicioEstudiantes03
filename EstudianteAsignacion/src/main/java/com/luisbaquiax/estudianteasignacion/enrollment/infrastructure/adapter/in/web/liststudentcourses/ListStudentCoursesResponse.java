package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.liststudentcourses;

public record ListStudentCoursesResponse(
        Long id,
        String codigo,
        String nombre,
        int cupo
) {
}
