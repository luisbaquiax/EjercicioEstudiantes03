package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse;

import java.time.LocalDate;

public record AssignCourseResult(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate fechaAsignacion
) {
}
