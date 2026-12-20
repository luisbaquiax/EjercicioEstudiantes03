package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.assigncourse;

import java.time.LocalDate;

public record AssignCourseResponse(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate fechaAsignacion
) {
}
